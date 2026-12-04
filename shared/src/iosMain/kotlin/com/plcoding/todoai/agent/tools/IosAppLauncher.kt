package com.plcoding.todoai.agent.tools

import com.plcoding.todoai.agent.domain.ToolException

class IosAppLauncher : AppLauncher {
    override fun open(name: String): String {
        throw ToolException(
            "Fonction indisponible sur iOS."
        )
    }
}
