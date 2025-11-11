package pro.jayeshseth.quiz.model.api

import pro.jayeshseth.quiz.model.response.QuizResponse
import retrofit2.Response
import retrofit2.http.GET

interface QuizApi {
    @GET("53846277a8fcb034e482906ccc0d12b2/raw")
    suspend fun getQuiz(): Response<List<QuizResponse>>
}