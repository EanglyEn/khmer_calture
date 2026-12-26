package com.eangly.khmer_calture.ui.quiz

import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CultureCategory
import kotlin.random.Random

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

    private fun itemQuestion(type: QuestionType, item: CulturalItem, all: List<CulturalItem>, random: Random): QuizQuestion {
        val others = all.filter { it.id != item.id }
        val sameCategory = others.filter { it.category == item.category }.shuffled(random)
        val rest = others.filter { it.category != item.category }.shuffled(random)
        val wrong = (sameCategory + rest).take(OPTIONS - 1)
        val options = (wrong + item).shuffled(random)
        return QuizQuestion(type, item, itemOptions = options, correctIndex = options.indexOf(item))
    }
}
