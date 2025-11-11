package pro.jayeshseth.quiz.presentation.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.valentinilk.shimmer.shimmer
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import pro.jayeshseth.quiz.model.dummyUIModel
import pro.jayeshseth.quiz.model.uiModel.QuizUIModel
import pro.jayeshseth.quiz.presentation.components.QuizContent
import pro.jayeshseth.quiz.presentation.components.QuizProgressIndicator
import pro.jayeshseth.quiz.presentation.states.QuizAction
import pro.jayeshseth.quiz.presentation.states.QuizState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    state: QuizState,
    model: QuizUIModel,
    onAction: (QuizAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    Crossfade(state) {
        when (it) {
            QuizState.Error -> {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text("Error!! check logs")
                }
            }

            QuizState.Loading -> LoadingScreen()

            QuizState.Success -> {
                RootQuizScreen(
                    model = model,
                    onAction = onAction,
                    modifier = modifier
                )
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RootQuizScreen(
    model: QuizUIModel,
    onAction: (QuizAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    val coroutineScope = rememberCoroutineScope()
    val pagerState = rememberPagerState { model.questions.questions.size }
    val feedback = LocalHapticFeedback.current

    val selectedIndex by remember(model.questions.questions, pagerState.currentPage) {
        mutableStateOf(
            model.questions.questions[pagerState.currentPage].selectedIndex
        )
    }

    var blink by remember(selectedIndex, pagerState.currentPage) {
        mutableStateOf(false)
    }

    LaunchedEffect(model.questions.questions) {
        if (selectedIndex != null) {
            blink = true
            delay(2000)
            pagerState.animateScrollToPage(pagerState.currentPage + 1)
            blink = false
        }
    }

    LaunchedEffect(model.questions.questions, selectedIndex) {
        if (pagerState.currentPage == model.questions.questions.lastIndex)
            if (selectedIndex != null) {
                delay(2000)
                onAction(
                    QuizAction.NavToResults
                )
            }
    }
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Quiz",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        },
        bottomBar = {
            OutlinedButton(
                enabled = selectedIndex == null,
                onClick = {
                    if (selectedIndex == null)
                        if (pagerState.currentPage != model.questions.questions.lastIndex)
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        else onAction(
                            QuizAction.NavToResults
                        )

                    feedback.performHapticFeedback(HapticFeedbackType.Confirm)
                },
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .navigationBarsPadding()
            ) {
                Text(
                    text = "Skip",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(vertical = 12.dp)
                )
            }
        }
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier
                .padding(it)
                .padding(horizontal = 20.dp)
        ) {
            QuizProgressIndicator(
                questionIndex = pagerState.currentPage + 1,
                totalQuestionIndex = model.questions.questions.size,
                currentStreak = model.currentStreak,
                blink = blink
            )
            HorizontalPager(
                state = pagerState,
                userScrollEnabled = false
            ) {
                val currentQuestion = model.questions.questions[it]
                QuizContent(currentQuestion = currentQuestion, onAction = onAction, pageIndex = it)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LoadingScreen(
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Quiz",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        },
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier
                .padding(it)
                .padding(horizontal = 20.dp)
        ) {
            Box(
                Modifier
                    .clip(CircleShape)
                    .height(20.dp)
                    .fillMaxWidth()
                    .shimmer()
                    .background(Color.LightGray)
            )

            Box(
                Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .height(200.dp)
                    .fillMaxWidth()
                    .shimmer()
                    .background(Color.LightGray)
            )

            repeat(5) {
                Box(
                    Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .height(60.dp)
                        .fillMaxWidth()
                        .shimmer()
                        .background(Color.LightGray)
                )
            }
        }
    }

}

@Preview
@Composable
private fun PreviewQuizScreen() {
    RootQuizScreen(
        model = dummyUIModel,
        onAction = {}
    )
}