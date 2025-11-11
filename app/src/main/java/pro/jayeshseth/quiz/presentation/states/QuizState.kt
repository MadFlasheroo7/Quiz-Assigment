package pro.jayeshseth.quiz.presentation.states

sealed class QuizState {
    data object Loading : QuizState()
    data object Success : QuizState()
    data object Error : QuizState()
}