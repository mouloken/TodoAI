package com.plcoding.todoai.chat.presentation

import androidx.compose.runtime.Composable

@Composable
expect fun VoiceInputButton(
    enabled: Boolean,
    onResult: (String) -> Unit
)
