package pro.jayeshseth.quiz.model.uiModel

import androidx.compose.runtime.Stable

@Stable
data class QuestionsModel(
    val questions: List<QuestionModel> = emptyList(),
)