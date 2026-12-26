package com.eangly.khmer_calture.ui.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val repository: KhmerCultureRepository,
    private val progress: ProgressRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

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
