package com.plcoding.todoai.agent.tools

import com.plcoding.todoai.agent.domain.*

interface AppLauncher {
    fun open(name: String): String
}

class OpenAppTool(
    private val launcher: AppLauncher
) : AgentTool {

    override val name = "open_app"

    override val description =
        "Opens an installed application when explicitly requested by the user."

    override val parameters = listOf(
        ToolParameter(
            name = "app_name",
            type = ToolParameter.Type.STRING,
            description = "Name of the application to open."
        )
    )

    override suspend fun execute(
        arguments: ToolArguments
    ): Map<String, Any?> {
        val app = arguments.string("app_name")
            ?: throw ToolException("Nom manquant.")

        val opened = launcher.open(app)

        return mapOf(
            "opened" to true,
            "application" to opened
        )
    }
}
