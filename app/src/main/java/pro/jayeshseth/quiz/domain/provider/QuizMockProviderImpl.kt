package pro.jayeshseth.quiz.domain.provider

import pro.jayeshseth.quiz.model.response.QuizResponse
import retrofit2.Response
import javax.inject.Inject

// TODO: add mock response
class QuizMockProviderImpl @Inject constructor(
) : QuizProvider {
    override suspend fun getQuiz(): Response<List<QuizResponse>> {
        TODO("Not yet implemented")
    }
}