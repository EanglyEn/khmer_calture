package com.eangly.khmer_calture.ui.quiz

import com.eangly.khmer_calture.data.repository.KhmerCultureSampleData
import com.eangly.khmer_calture.data.repository.ProgressRepository
import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import com.eangly.khmer_calture.testing.FakeProgressRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import kotlin.random.Random

@OptIn(ExperimentalCoroutinesApi::class)
class QuizGeneratorTest {

    private val items = KhmerCultureSampleData.items
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(testDispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun tenQuestions_aboutDifferentItems_eachWithFourOptionsAndTheRightAnswerAmongThem() {
        val questions = QuizGenerator.generate(items, Random(42))

        assertEquals(QuizGenerator.QUESTION_COUNT, questions.size)
        assertEquals(questions.size, questions.map { it.item.id }.toSet().size)
        questions.forEach { q ->
            assertEquals(4, q.optionCount)
            when (q.type) {
                QuestionType.CATEGORY -> {
                    assertEquals(q.item.category, q.categoryOptions[q.correctIndex])
                    assertEquals(4, q.categoryOptions.toSet().size)
                }
                else -> {
                    assertEquals(q.item, q.itemOptions[q.correctIndex])
                    assertEquals(4, q.itemOptions.toSet().size)
                }
            }
        }
    }

    @Test
    fun allThreeKindsOfQuestionAreAsked() {
        val types = QuizGenerator.generate(items, Random(7)).map { it.type }.toSet()
        assertEquals(QuestionType.entries.toSet(), types)
    }

    @Test
    fun playingThroughCountsRightAnswers_andSavesTheBestScore() = runTest {
        val progress: ProgressRepository = FakeProgressRepository()
        val viewModel = QuizViewModel(OfflineKhmerCultureRepository(KhmerCultureSampleData.items), progress)
        testDispatcher.scheduler.advanceUntilIdle()

        // Answer every question correctly except the first.
        val questions = viewModel.uiState.value.questions
        questions.forEachIndexed { i, q ->
            viewModel.answer(if (i == 0) (q.correctIndex + 1) % q.optionCount else q.correctIndex)
            viewModel.next()
        }
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state.finished)
        assertEquals(questions.size - 1, state.score)
        assertEquals(questions.size - 1, (progress as FakeProgressRepository).bestQuizScore.value)
    }

    @Test
    fun answeringTwice_onlyCountsTheFirstAnswer() = runTest {
        val viewModel = QuizViewModel(OfflineKhmerCultureRepository(KhmerCultureSampleData.items), FakeProgressRepository())
        testDispatcher.scheduler.advanceUntilIdle()
        val q = viewModel.uiState.value.questions.first()

        viewModel.answer((q.correctIndex + 1) % q.optionCount)
        viewModel.answer(q.correctIndex)

        assertEquals(0, viewModel.uiState.value.score)
    }
}
