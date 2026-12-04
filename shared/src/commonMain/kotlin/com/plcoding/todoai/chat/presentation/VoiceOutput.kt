
package com.plcoding.todoai.chat.presentation

import androidx.compose.runtime.Composable

@Composable
expect fun VoiceOutput(
    text: String?,
    enabled: Boolean
)
