package pro.jayeshseth.quiz.presentation.states

sealed class QuizEffects {
    data object NavToResult: QuizEffects()
    data object NavToQuiz: QuizEffects()
    data class ShowToast(val message: String): QuizEffects()
}