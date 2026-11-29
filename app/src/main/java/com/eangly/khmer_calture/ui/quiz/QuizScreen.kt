package com.eangly.khmer_calture.ui.quiz

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.ui.components.ItemPhoto
import com.eangly.khmer_calture.ui.components.ScreenTopBar
import com.eangly.khmer_calture.ui.components.bottomListPadding
import com.eangly.khmer_calture.ui.components.cardBorder
import com.eangly.khmer_calture.ui.components.cardColor
import com.eangly.khmer_calture.ui.language.localName
import com.eangly.khmer_calture.ui.language.localShortDescription
import com.eangly.khmer_calture.ui.language.localTitle
import com.eangly.khmer_calture.ui.language.otherTitle

@Composable
fun QuizScreen(
    uiState: QuizUiState,
    onAnswer: (Int) -> Unit,
    onNext: () -> Unit,
    onRestart: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxSize()) {
        ScreenTopBar(
            title = stringResource(R.string.quiz_title),
            subtitle = stringResource(R.string.quiz_subtitle),
            onBack = onBack,
        )
        val question = uiState.current
        when {
            uiState.finished -> Results(uiState, onRestart, onBack)
            question != null -> Question(uiState, question, onAnswer, onNext)
        }
    }
}

@Composable
private fun Question(uiState: QuizUiState, question: QuizQuestion, onAnswer: (Int) -> Unit, onNext: () -> Unit) {
    val total = uiState.questions.size
    Column(
        Modifier
            .verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, bottom = bottomListPadding()),
    ) {
        Text(
            stringResource(R.string.quiz_progress, uiState.index + 1, total),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { (uiState.index + 1) / total.toFloat() },
            modifier = Modifier.fillMaxWidth().clip(MaterialTheme.shapes.small),
        )
        Spacer(Modifier.height(16.dp))

        val item = question.item
        when (question.type) {
            QuestionType.PHOTO -> {
                Text(stringResource(R.string.quiz_q_photo), style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(12.dp))
                ItemPhoto(
                    item = item,
                    fallbackIconSize = 120.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(MaterialTheme.shapes.large),
                )
            }
            QuestionType.CATEGORY ->
                Text(stringResource(R.string.quiz_q_category, item.localTitle()), style = MaterialTheme.typography.titleLarge)
            QuestionType.OTHER_NAME ->
                Text(stringResource(R.string.quiz_q_other_name, item.localTitle()), style = MaterialTheme.typography.titleLarge)
        }
        Spacer(Modifier.height(16.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            repeat(question.optionCount) { i ->
                val label = when (question.type) {
                    QuestionType.PHOTO -> question.itemOptions[i].localTitle()
                    QuestionType.OTHER_NAME -> question.itemOptions[i].otherTitle()
                    QuestionType.CATEGORY -> question.categoryOptions[i].localName()
                }
                AnswerOption(
                    label = label,
                    state = when {
                        uiState.selected == null -> AnswerState.OPEN
                        i == question.correctIndex -> AnswerState.CORRECT
                        i == uiState.selected -> AnswerState.WRONG
                        else -> AnswerState.OTHER
                    },
                    onClick = { onAnswer(i) },
                )
            }
        }

        if (uiState.selected != null) {
            Spacer(Modifier.height(16.dp))
            val right = uiState.selected == question.correctIndex
            Text(
                stringResource(if (right) R.string.quiz_right else R.string.quiz_wrong),
                style = MaterialTheme.typography.titleMedium,
                color = if (right) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
            )
            Text(
                "${item.localTitle()} · ${item.otherTitle()}: ${item.localShortDescription()}",
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(Modifier.height(16.dp))
            Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(if (uiState.index + 1 < total) R.string.quiz_next else R.string.quiz_see_results))
            }
        }
    }
}

private enum class AnswerState { OPEN, CORRECT, WRONG, OTHER }

@Composable
private fun AnswerOption(label: String, state: AnswerState, onClick: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    val container = when (state) {
        AnswerState.CORRECT -> scheme.primaryContainer
        AnswerState.WRONG -> scheme.errorContainer
        else -> cardColor()
    }
    val border = when (state) {
        AnswerState.CORRECT -> BorderStroke(2.dp, scheme.primary)
        AnswerState.WRONG -> BorderStroke(2.dp, scheme.error)
        else -> cardBorder()
    }
    Card(
        onClick = onClick,
        enabled = state == AnswerState.OPEN,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = container,
            disabledContainerColor = container,
            disabledContentColor = scheme.onSurface,
        ),
        border = border,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            when (state) {
                AnswerState.CORRECT -> Icon(Icons.Rounded.CheckCircle, contentDescription = stringResource(R.string.quiz_right), tint = scheme.primary)
                AnswerState.WRONG -> Icon(Icons.Rounded.Cancel, contentDescription = stringResource(R.string.quiz_wrong), tint = scheme.error)
                else -> Unit
            }
        }
    }
}

@Composable
private fun Results(uiState: QuizUiState, onRestart: () -> Unit, onBack: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
    ) {
        Icon(
            Icons.Rounded.EmojiEvents,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(72.dp),
        )
        Spacer(Modifier.height(12.dp))
        Text(
            stringResource(R.string.quiz_score, uiState.score, uiState.questions.size),
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            stringResource(R.string.quiz_best, uiState.bestScore),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = onBack) { Text(stringResource(R.string.back)) }
            Spacer(Modifier.width(4.dp))
            Button(onClick = onRestart) { Text(stringResource(R.string.quiz_play_again)) }
        }
    }
}
