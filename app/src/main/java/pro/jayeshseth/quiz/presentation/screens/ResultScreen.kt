package pro.jayeshseth.quiz.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pro.jayeshseth.quiz.model.dummyUIModel
import pro.jayeshseth.quiz.model.uiModel.QuizUIModel
import pro.jayeshseth.quiz.presentation.components.InfoCard
import pro.jayeshseth.quiz.presentation.states.QuizAction

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    model: QuizUIModel,
    onAction: (QuizAction) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Quiz Result",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        },
        bottomBar = {
            Button(
                onClick = {
                    onAction(
                        QuizAction.NavToQuiz
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .navigationBarsPadding()
            ) {
                Text(
                    text = "Restart Quiz",
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .padding(vertical = 12.dp)
                )
            }
        }
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(25.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(it)
                .padding(horizontal = 20.dp)
                .fillMaxSize()
        ) {
            Text(
                text = "Congratulations!",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.displayMedium,
            )
            Text(
                text = "You have completed the quiz. Here are the Result",
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

                InfoCard(
                    title = "Correct Answers",
                    info = "${model.correctAnswer}/10",
                    modifier = Modifier.weight(1f)
                )
                InfoCard(
                    title = "Highest Streak",
                    info = model.highestStreak.toString(),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}


@Preview
@Composable
private fun PreviewQuizScreen() {
    ResultScreen(
        model = dummyUIModel,
        onAction = {}
    )
}