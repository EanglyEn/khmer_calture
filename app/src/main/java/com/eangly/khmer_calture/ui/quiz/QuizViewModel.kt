package com.eangly.khmer_calture.ui.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import com.eangly.khmer_calture.data.repository.ProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random

enum class QuestionType {
    /** Shows the item's photo: which item is it? */
    PHOTO,

    /** Names the item: which category is it in? */
    CATEGORY,

    /** Names the item in one language: what is it called in the other? */
    OTHER_NAME,
}

/** One question. Answers are items (photo, other name) or categories, with [correctIndex] among them. */
data class QuizQuestion(
    val type: QuestionType,
    val item: CulturalItem,
    val itemOptions: List<CulturalItem> = emptyList(),
    val categoryOptions: List<CultureCategory> = emptyList(),
    val correctIndex: Int,
) {
    val optionCount: Int get() = if (type == QuestionType.CATEGORY) categoryOptions.size else itemOptions.size
}

data class QuizUiState(
    val questions: List<QuizQuestion> = emptyList(),
    val index: Int = 0,
    /** The option picked for the current question; null until the user answers. */
    val selected: Int? = null,
    val score: Int = 0,
    val finished: Boolean = false,
    val bestScore: Int = 0,
) {
    val current: QuizQuestion? get() = questions.getOrNull(index)
}

/** Builds quiz questions from the items. Pure, so tests can check it with a fixed [Random]. */
object QuizGenerator {

    const val QUESTION_COUNT = 10
    private const val OPTIONS = 4

    fun generate(items: List<CulturalItem>, random: Random, count: Int = QUESTION_COUNT): List<QuizQuestion> {
        if (items.size < OPTIONS) return emptyList()
        val types = QuestionType.entries
        return items.shuffled(random).take(count).mapIndexed { i, item ->
            when (types[i % types.size]) {
                QuestionType.PHOTO -> itemQuestion(QuestionType.PHOTO, item, items, random)
                QuestionType.OTHER_NAME -> itemQuestion(QuestionType.OTHER_NAME, item, items, random)
                QuestionType.CATEGORY -> {
                    val wrong = CultureCategory.entries.filter { it != item.category }.shuffled(random).take(OPTIONS - 1)
                    val options = (wrong + item.category).shuffled(random)
                    QuizQuestion(QuestionType.CATEGORY, item, categoryOptions = options, correctIndex = options.indexOf(item.category))
                }
            }
        }.shuffled(random)
    }

    /** Three wrong answers, from the same category when possible so the question isn't too easy. */
    private fun itemQuestion(type: QuestionType, item: CulturalItem, all: List<CulturalItem>, random: Random): QuizQuestion {
        val others = all.filter { it.id != item.id }
        val sameCategory = others.filter { it.category == item.category }.shuffled(random)
        val rest = others.filter { it.category != item.category }.shuffled(random)
        val wrong = (sameCategory + rest).take(OPTIONS - 1)
        val options = (wrong + item).shuffled(random)
        return QuizQuestion(type, item, itemOptions = options, correctIndex = options.indexOf(item))
    }
}

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val repository: KhmerCultureRepository,
    private val progress: ProgressRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    /** Fresh questions every time the quiz is played. */
    var random: Random = Random.Default

    init {
        restart()
    }

    fun restart() {
        viewModelScope.launch {
            val items = repository.getAllItems().first()
            _uiState.value = QuizUiState(
                questions = QuizGenerator.generate(items, random),
                bestScore = progress.bestQuizScore.first(),
            )
        }
    }

    fun answer(option: Int) {
        _uiState.update { state ->
            val question = state.current ?: return@update state
            if (state.selected != null) return@update state
            state.copy(selected = option, score = state.score + if (option == question.correctIndex) 1 else 0)
        }
    }

    fun next() {
        val state = _uiState.value
        if (state.selected == null) return
        if (state.index + 1 < state.questions.size) {
            _uiState.value = state.copy(index = state.index + 1, selected = null)
        } else {
            _uiState.value = state.copy(finished = true, bestScore = maxOf(state.bestScore, state.score))
            viewModelScope.launch { progress.recordQuizScore(state.score) }
        }
    }
}
