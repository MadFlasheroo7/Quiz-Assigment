package pro.jayeshseth.quiz.domain.provider

import pro.jayeshseth.quiz.model.response.QuizResponse
import retrofit2.Response

interface QuizProvider {
    suspend fun getQuiz(): Response<List<QuizResponse>>
}