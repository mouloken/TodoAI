package com.plcoding.todoai.agent.tools

import android.content.Context
import android.content.Intent
import android.provider.Settings
import com.plcoding.todoai.agent.domain.ToolException
import java.text.Normalizer
import java.util.Locale

class AndroidAppLauncher(
    private val context: Context
) : AppLauncher {

    private fun normalize(value: String): String =
        Normalizer.normalize(value, Normalizer.Form.NFD)
            .replace(Regex("\\p{M}+"), "")
            .lowercase(Locale.ROOT)
            .trim()

    override fun open(name: String): String {
        val target = normalize(name)

        if (target in listOf("parametres", "settings", "reglages")) {
            context.startActivity(
                Intent(Settings.ACTION_SETTINGS)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
            return "Parametres"
        }

        val pm = context.packageManager

        val query = Intent(Intent.ACTION_MAIN)
            .addCategory(Intent.CATEGORY_LAUNCHER)

        val apps = pm.queryIntentActivities(query, 0)

        val matches = apps.filter {
            normalize(it.loadLabel(pm).toString()) == target
        }.distinctBy { it.activityInfo.packageName }

        if (matches.size != 1) {
            throw ToolException(
                "Application introuvable ou nom ambigu : $name"
            )
        }

        val app = matches.first()
        val intent = pm.getLaunchIntentForPackage(
            app.activityInfo.packageName
        ) ?: throw ToolException(
            "Impossible d'ouvrir $name"
        )

        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)

        return app.loadLabel(pm).toString()
    }
}
