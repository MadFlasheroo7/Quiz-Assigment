package pro.jayeshseth.quiz.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun OptionContent(
    option: String,
    modifier: Modifier = Modifier,
    isSelected: Boolean = false,
    isCorrect: Boolean = false,
    onClick: () -> Unit
) {

    val shape by animateDpAsState(
        targetValue = if (isSelected) 12.dp else 50.dp
    )

    val bgColor by animateColorAsState(
        targetValue = when {
            isSelected -> {
                if (isCorrect.not())
                    MaterialTheme.colorScheme.error
                else Color(0xFF8ED30C)
            }

            else -> {
                MaterialTheme.colorScheme.secondary
            }
        }
    )
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(shape))
            .background(bgColor)
            .padding(12.dp)
            .clickable(
                onClick = onClick
            )
    ) {
        Text(
            text = option,
            color = MaterialTheme.colorScheme.onSecondary,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}

@Preview
@Composable
private fun PreviewOptionContent() {
    OptionContent("Android") {}
}