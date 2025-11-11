package pro.jayeshseth.quiz.domain.transformer

import pro.jayeshseth.quiz.model.response.QuizResponse
import pro.jayeshseth.quiz.model.uiModel.QuestionModel
import pro.jayeshseth.quiz.model.uiModel.QuestionsModel
import javax.inject.Inject

interface QuizTransformer {
    fun map(response: List<QuizResponse>): QuestionsModel
}

class QuizTransformerImpl @Inject constructor() : QuizTransformer {
    override fun map(response: List<QuizResponse>): QuestionsModel {
        return QuestionsModel(
            questions = response.map {
                QuestionModel(
                    id = it.id,
                    question = it.question,
                    correctOptionIndex = it.correctOptionIndex,
                    options = it.options
                )
            }
        )
    }
}