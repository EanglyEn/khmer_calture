package com.eangly.khmer_calture.ui.quiz

import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory

enum class QuestionType {
    PHOTO,

    CATEGORY,

    OTHER_NAME,
}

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
    val selected: Int? = null,
    val score: Int = 0,
    val finished: Boolean = false,
    val bestScore: Int = 0,
) {
    val current: QuizQuestion? get() = questions.getOrNull(index)
}
