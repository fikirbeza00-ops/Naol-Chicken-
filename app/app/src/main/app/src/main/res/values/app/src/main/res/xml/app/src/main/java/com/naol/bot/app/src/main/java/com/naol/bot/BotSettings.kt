
package com.naol.bot

object BotSettings {

    var betAmount: Int = 100

    var cashoutTarget: Double = 1.01

    var stopLoss: Int = 500

    var profitTarget: Int = 500

    var strategyMode: Int = 1

    var scanIntervalMs: Long = 100L

    fun validate(): Boolean {
        return betAmount > 0 &&
                cashoutTarget >= 1.01 &&
                stopLoss > 0 &&
                profitTarget > 0 &&
                scanIntervalMs >= 50L
    }
}
