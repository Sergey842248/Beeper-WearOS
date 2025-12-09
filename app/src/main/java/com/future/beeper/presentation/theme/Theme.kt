package com.future.beeper.presentation.theme

import androidx.compose.runtime.Composable
import androidx.wear.compose.material.MaterialTheme

/**
 * Beeper theme for WearOS
 */
@Composable
fun BeeperTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        content = content
    )
}
