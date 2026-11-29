
package com.naol.bot

object BotState {

    @Volatile
    var isRunning: Boolean = false

    @Volatile
    var status: String = "Bot stopped"

    @Volatile
    var scanCount: Long = 0

    @Volatile
    var lastDecision: String = "WAIT"

    fun reset() {
        isRunning = false
        status = "Bot stopped"
        scanCount = 0
        lastDecision = "WAIT"
    }
}
