package pro.jayeshseth.quiz.domain.provider

import pro.jayeshseth.quiz.model.api.QuizApi
import pro.jayeshseth.quiz.model.response.QuizResponse
import retrofit2.Response
import javax.inject.Inject

class QuizRemoteProviderImpl @Inject constructor(
    private val api: QuizApi
) : QuizProvider {
    override suspend fun getQuiz(): Response<List<QuizResponse>> = api.getQuiz()
}