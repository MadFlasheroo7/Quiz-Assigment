package pro.jayeshseth.quiz.model.response

data class QuizResponse(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctOptionIndex: Int
)