package com.plcoding.todoai.chat.presentation

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

@Composable
actual fun VoiceInputButton(
    enabled: Boolean,
    onResult: (String) -> Unit
) {
    val context = LocalContext.current

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data
                ?.getStringArrayListExtra(
                    RecognizerIntent.EXTRA_RESULTS
                )
                ?.firstOrNull()
                ?.let(onResult)
        }
    }

    IconButton(
        enabled = enabled,
        onClick = {
            val intent = Intent(
                RecognizerIntent.ACTION_RECOGNIZE_SPEECH
            ).apply {
                putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                )
                putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE,
                    "fr-FR"
                )
                putExtra(
                    RecognizerIntent.EXTRA_PROMPT,
                    "Parlez à MouloSoft AI"
                )
                putExtra(
                    RecognizerIntent.EXTRA_PREFER_OFFLINE,
                    true
                )
            }

            try {
                launcher.launch(intent)
            } catch (e: Exception) {
                Toast.makeText(
                    context,
                    "Reconnaissance vocale indisponible",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    ) {
        Text("🎙")
    }
}
