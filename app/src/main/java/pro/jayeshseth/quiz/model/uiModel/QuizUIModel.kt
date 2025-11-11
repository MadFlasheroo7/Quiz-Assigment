package pro.jayeshseth.quiz.model.uiModel

import androidx.compose.runtime.Stable

@Stable
data class QuizUIModel(
    val currentStreak: Int = 0,
    val highestStreak: Int = 0,
    val correctAnswer: Int = 0,
    val questions: QuestionsModel = QuestionsModel()
)