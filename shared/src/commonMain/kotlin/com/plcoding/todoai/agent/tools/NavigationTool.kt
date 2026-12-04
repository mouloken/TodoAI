package com.plcoding.todoai.agent.tools

import com.plcoding.todoai.agent.domain.*

interface ScreenNavigator {
    suspend fun navigate(action: String): Boolean
}

class NavigationTool(
    private val navigator: ScreenNavigator
) : AgentTool {

    override val name = "navigate_screen"

    override val description =
        "Navigate Android only when explicitly requested by the user. Actions: back, home."

    override val parameters = listOf(
        ToolParameter(
            name = "action",
            type = ToolParameter.Type.STRING,
            description = "back or home"
        )
    )

    override suspend fun execute(
        arguments: ToolArguments
    ): Map<String, Any?> {
        val action = arguments.string("action")
            ?: throw ToolException("Action manquante.")

        if (action !in listOf("back", "home")) {
            throw ToolException("Action inconnue.")
        }

        if (!navigator.navigate(action)) {
            throw ToolException("Navigation indisponible. Verifiez le service d'accessibilite.")
        }

        return mapOf(
            "success" to true,
            "action" to action
        )
    }
}
