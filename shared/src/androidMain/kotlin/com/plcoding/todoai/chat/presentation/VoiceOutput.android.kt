
package com.plcoding.todoai.chat.presentation

import android.speech.tts.TextToSpeech
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

@Composable
actual fun VoiceOutput(
    text: String?,
    enabled: Boolean
) {
    val context = LocalContext.current
    var engine by remember {
        mutableStateOf<TextToSpeech?>(null)
    }
    var ready by remember {
        mutableStateOf(false)
    }

    DisposableEffect(context) {
        val tts = TextToSpeech(context) { status ->
            ready = status == TextToSpeech.SUCCESS
        }
        engine = tts

        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    LaunchedEffect(text, enabled, ready) {
        val tts = engine
        if (!enabled) {
            tts?.stop()
        } else if (ready && tts != null && !text.isNullOrBlank()) {
            val result = tts.setLanguage(Locale.FRANCE)
            if (result >= 0) {
                tts.setSpeechRate(0.95f)
                tts.setPitch(1.0f)
                tts.speak(
                    text,
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    "moulosoft_response"
                )
            }
        }
    }
}
