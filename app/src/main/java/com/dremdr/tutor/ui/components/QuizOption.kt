package com.dremdr.tutor.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

enum class QuizOptionState { IDLE, SELECTED, CORRECT, INCORRECT }

@Composable
fun QuizOption(
    label: String,
    text: String,
    state: QuizOptionState,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor by animateColorAsState(
        targetValue = when (state) {
            QuizOptionState.IDLE -> MaterialTheme.colorScheme.surface
            QuizOptionState.SELECTED -> MaterialTheme.colorScheme.primaryContainer
            QuizOptionState.CORRECT -> Color(0xFF1B5E20).copy(alpha = 0.15f)
            QuizOptionState.INCORRECT -> MaterialTheme.colorScheme.errorContainer
        },
        animationSpec = tween(300),
        label = "bg"
    )

    val borderColor by animateColorAsState(
        targetValue = when (state) {
            QuizOptionState.IDLE -> MaterialTheme.colorScheme.outline
            QuizOptionState.SELECTED -> MaterialTheme.colorScheme.primary
            QuizOptionState.CORRECT -> Color(0xFF2E7D32)
            QuizOptionState.INCORRECT -> MaterialTheme.colorScheme.error
        },
        animationSpec = tween(300),
        label = "border"
    )

    val contentColor = when (state) {
        QuizOptionState.CORRECT -> Color(0xFF1B5E20)
        QuizOptionState.INCORRECT -> MaterialTheme.colorScheme.error
        QuizOptionState.SELECTED -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.onSurface
    }

    val shape = RoundedCornerShape(12.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .border(
                width = if (state != QuizOptionState.IDLE) 2.dp else 1.dp,
                color = borderColor,
                shape = shape
            )
            .then(
                if (enabled) Modifier.clickable(onClick = onClick)
                else Modifier
            )
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(6.dp),
            color = borderColor.copy(alpha = 0.2f),
            modifier = Modifier.size(32.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = borderColor
                )
            }
        }

        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = contentColor,
            modifier = Modifier.weight(1f)
        )

        when (state) {
            QuizOptionState.CORRECT -> Icon(
                Icons.Filled.Check,
                contentDescription = "Correcto",
                tint = Color(0xFF2E7D32),
                modifier = Modifier.size(20.dp)
            )
            QuizOptionState.INCORRECT -> Icon(
                Icons.Filled.Close,
                contentDescription = "Incorrecto",
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(20.dp)
            )
            else -> {}
        }
    }
}
