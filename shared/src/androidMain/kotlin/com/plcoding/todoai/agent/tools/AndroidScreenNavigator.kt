package com.plcoding.todoai.agent.tools

import com.plcoding.todoai.MouloAccessibilityService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AndroidScreenNavigator : ScreenNavigator {

    override suspend fun navigate(
        action: String
    ): Boolean = withContext(Dispatchers.Main) {

        val service = MouloAccessibilityService.instance
            ?: return@withContext false

        when (action) {
            "back" -> service.goBack()
            "home" -> service.goHome()
            else -> false
        }
    }
}
