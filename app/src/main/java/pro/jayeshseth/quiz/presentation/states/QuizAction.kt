package pro.jayeshseth.quiz.presentation.states

sealed class QuizAction {
    data class SelectAnswer(val index: Int, val pageIndex: Int) : QuizAction()
    data object NavToResults : QuizAction()
    data object NavToQuiz : QuizAction()
}