package pro.jayeshseth.quiz.presentation.components

import androidx.compose.animation.animateColor
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pro.jayeshseth.quiz.R

private val Orange = Color(0xFFFF5722)

@Composable
fun QuizProgressIndicator(
    questionIndex: Int,
    totalQuestionIndex: Int,
    currentStreak: Int,
    blink: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            val iconsToTint = if (currentStreak >= 3) (currentStreak / 2) else 0
            repeat(5) { index ->
                val animatedColor by animateColorAsState(
                    targetValue = if (index < iconsToTint) Orange else MaterialTheme.colorScheme.secondary,
                    animationSpec = tween(durationMillis = 500),
                    label = "streak_icon_color_animation"
                )
                Icon(
                    painter = painterResource(R.drawable.streak),
                    contentDescription = "streak",
                    tint = animatedColor
                )
            }
        }
        Text(
            text = "Question $questionIndex/$totalQuestionIndex",
            style = MaterialTheme.typography.titleMedium,
        )
        val animatedProgress by animateFloatAsState(
            targetValue = (questionIndex + 1) / totalQuestionIndex.toFloat(),
            animationSpec = ProgressIndicatorDefaults.ProgressAnimationSpec
        )

        val infiniteTransition = rememberInfiniteTransition(label = "blinking_track_color")
        val blinkingColor by infiniteTransition.animateColor(
            initialValue = Color.Green.copy(alpha = 0.5f),
            targetValue = Color.Green.copy(alpha = 0.12f),
            animationSpec = infiniteRepeatable(
                animation = tween(500)
            ),
            label = "blinking_track_color_animation"
        )

        val trackColor = if (blink) {
            blinkingColor
        } else MaterialTheme.colorScheme.primary
        LinearProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape = CircleShape)
                .height(12.dp),
            color = trackColor,
            trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
            strokeCap = ProgressIndicatorDefaults.LinearStrokeCap
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewQuizProgressIndicator() {
    QuizProgressIndicator(
        questionIndex = 1,
        totalQuestionIndex = 10,
        currentStreak = 6,
        blink = false
    )
}
