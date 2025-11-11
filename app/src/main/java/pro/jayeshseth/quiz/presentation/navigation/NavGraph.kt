package pro.jayeshseth.quiz.presentation.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import kotlinx.coroutines.flow.collectLatest
import pro.jayeshseth.quiz.domain.viewModels.QuizViewModel
import pro.jayeshseth.quiz.presentation.screens.QuizScreen
import pro.jayeshseth.quiz.presentation.screens.ResultScreen
import pro.jayeshseth.quiz.presentation.states.QuizEffects

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val viewModel = hiltViewModel<QuizViewModel>()
    val uiModel by viewModel.uiModel.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                QuizEffects.NavToQuiz -> {
                    navController.navigate(QuizRoute) {
                        popUpTo(ResultRoute) {
                            inclusive = true
                        }
                    }
                }

                QuizEffects.NavToResult -> {
                    navController.navigate(ResultRoute) {
                        popUpTo(QuizRoute) {
                            inclusive = true
                        }
                    }
                }

                is QuizEffects.ShowToast -> {

                }
            }
        }
    }
    NavHost(
        navController = navController,
        startDestination = QuizRoute,
        modifier = modifier
    ) {
        composable<QuizRoute>(
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(400, easing = LinearEasing)
                )
            },
//            exitTransition = {
//                slideOutOfContainer(
//                    towards = AnimatedContentTransitionScope.SlideDirection.Right,
//                    animationSpec = tween(400, easing = LinearEasing)
//                )
//            }
        ) {
            QuizScreen(
                state = viewModel.state.value,
                model = uiModel,
                onAction = viewModel::onAction
            )
        }
        composable<ResultRoute>(
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(400)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Start,
                    animationSpec = tween(400)
                )
            }
        ) {
            ResultScreen(
                model = uiModel,
                onAction = viewModel::onAction
            )
        }
    }
}