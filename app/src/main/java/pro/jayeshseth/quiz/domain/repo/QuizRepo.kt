package pro.jayeshseth.quiz.domain.repo

import android.util.Log
import pro.jayeshseth.quiz.API_QUIZ_PROVIDER
import pro.jayeshseth.quiz.domain.provider.QuizProvider
import pro.jayeshseth.quiz.domain.transformer.QuizTransformer
import pro.jayeshseth.quiz.model.uiModel.QuestionsModel
import pro.jayeshseth.quiz.util.NetworkError
import pro.jayeshseth.quiz.util.Result
import javax.inject.Inject
import javax.inject.Named

interface QuizRepo {
    suspend fun getQuiz(): Result<QuestionsModel, NetworkError>
}

class QuizRepoImpl @Inject constructor(
    @Named(API_QUIZ_PROVIDER)
    private val provider: QuizProvider,
    private val transformer: QuizTransformer,
) : QuizRepo {
    override suspend fun getQuiz(): Result<QuestionsModel, NetworkError> {
        return try {
            val response = provider.getQuiz().body()
            if (response != null) {
                Result.Success(transformer.map(response))
            } else {
                Result.Error(NetworkError.UNKNOWN)
            }
        } catch (e: Exception) {
            Log.e("TAG", "getQuiz: ${e.message}")
            Result.Error(NetworkError.UNKNOWN)
        }
    }
}