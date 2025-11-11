package pro.jayeshseth.quiz.presentation.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pro.jayeshseth.quiz.model.dummyQuestions
import pro.jayeshseth.quiz.model.uiModel.QuestionModel
import pro.jayeshseth.quiz.presentation.states.QuizAction

@Composable
fun QuizContent(
    currentQuestion: QuestionModel,
    pageIndex: Int,
    onAction: (QuizAction) -> Unit,
    modifier: Modifier = Modifier
) {
    val feedback = LocalHapticFeedback.current
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .animateContentSize()
            .fillMaxSize()
    ) {
        Text(
            text = currentQuestion.question,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.headlineMedium,
        )
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),

            ) {
            itemsIndexed(currentQuestion.options) { index, item ->
                OptionContent(
                    option = item,
                    isSelected = currentQuestion.selectedIndex?.let {
                        currentQuestion.selectedIndex == index || index == currentQuestion.correctOptionIndex
                    } ?: false,
                    isCorrect = currentQuestion.selectedIndex?.let {
                        index == currentQuestion.correctOptionIndex
                    } ?: false,
                ) {
                    if (currentQuestion.selectedIndex == null) {
                        onAction(QuizAction.SelectAnswer(index, pageIndex))
                        feedback.performHapticFeedback(HapticFeedbackType.Confirm)
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewQuizContent() {
    QuizContent(dummyQuestions.questions.first(), 1, {})
}