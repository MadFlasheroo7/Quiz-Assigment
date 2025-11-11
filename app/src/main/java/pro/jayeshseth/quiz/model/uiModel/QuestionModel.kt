package pro.jayeshseth.quiz.model.uiModel

import androidx.compose.runtime.Stable
import pro.jayeshseth.quiz.Answer

@Stable
data class QuestionModel(
    val id: Int = 0,
    val question: String = "",
    val correctOptionIndex: Int = 0,
    val selectedIndex: Int? = null,
    val options: List<Answer> = emptyList()
)