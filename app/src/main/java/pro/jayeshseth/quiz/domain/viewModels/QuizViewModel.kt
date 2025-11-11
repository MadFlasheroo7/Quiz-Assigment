package pro.jayeshseth.quiz.domain.viewModels

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import pro.jayeshseth.quiz.domain.repo.QuizRepo
import pro.jayeshseth.quiz.model.uiModel.QuestionsModel
import pro.jayeshseth.quiz.model.uiModel.QuizUIModel
import pro.jayeshseth.quiz.presentation.states.QuizAction
import pro.jayeshseth.quiz.presentation.states.QuizEffects
import pro.jayeshseth.quiz.presentation.states.QuizState
import pro.jayeshseth.quiz.util.onError
import pro.jayeshseth.quiz.util.onSuccess
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val repo: QuizRepo
) : ViewModel() {

    val state = mutableStateOf<QuizState>(QuizState.Loading)
    private val _uiModel = MutableStateFlow(QuizUIModel())
    val uiModel = _uiModel.asStateFlow()

    private val _effect = MutableSharedFlow<QuizEffects>()
    val effect = _effect.asSharedFlow()

    init {
        getQuiz()
    }

    fun onAction(action: QuizAction) {
        when (action) {
            QuizAction.NavToResults -> {
                calculateCorrectAnswers()
                triggerEffect(QuizEffects.NavToResult)
            }

            is QuizAction.SelectAnswer -> {
                checkAnswer(action.index, action.pageIndex)
            }

            QuizAction.NavToQuiz -> {
                resetQuiz()
                triggerEffect(QuizEffects.NavToQuiz)
            }
        }
    }

    private fun getQuiz() {
        viewModelScope.launch(Dispatchers.IO) {
            state.value = QuizState.Loading
            repo.getQuiz().onSuccess { res ->
                Log.d("TAG", "getQuiz: $res")
                _uiModel.update {
                    it.copy(
                        questions = res
                    )
                }
                state.value = QuizState.Success
            }.onError {
                Log.e("TAG", "getQuiz: $it")
                state.value = QuizState.Error
            }
        }
    }

    private fun resetQuiz() {
        viewModelScope.launch {
            _uiModel.update {
                it.copy(
                    currentStreak = 0,
                    questions = QuestionsModel()
                )
            }
            getQuiz()
        }
    }

    fun checkAnswer(selectedIndex: Int, pageIndex: Int) {
        var streak = 0
        var highestStreak = 0
        _uiModel.update {
            val list = it.questions.questions.mapIndexed { index, model ->
                if (index == pageIndex) {
                    model.copy(selectedIndex = selectedIndex)
                } else {
                    model
                }
            }

            list.forEach { question ->
                if (question.selectedIndex != null && question.selectedIndex == question.correctOptionIndex) {
                    streak++
                } else if (question.selectedIndex != null) {
                    streak = 0
                }
            }

            if (streak > highestStreak) {
                highestStreak = streak
            }

            it.copy(
                questions = it.questions.copy(
                    questions = list
                ),
                currentStreak = streak,
                highestStreak = highestStreak
            )
        }
    }

    private fun calculateCorrectAnswers() {
        _uiModel.update { model ->
            model.copy(
                correctAnswer = _uiModel.value.questions.questions
                    .filter { it.selectedIndex != null && it.selectedIndex == it.correctOptionIndex }
                    .size
            )
        }
    }

    private fun triggerEffect(effect: QuizEffects) {
        viewModelScope.launch {
            _effect.emit(effect)
        }
    }
}