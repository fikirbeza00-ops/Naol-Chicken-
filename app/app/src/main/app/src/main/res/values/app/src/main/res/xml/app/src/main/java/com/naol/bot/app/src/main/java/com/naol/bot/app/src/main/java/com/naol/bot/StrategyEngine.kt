
package com.naol.bot

data class GameObservation(
    val nextLaneCarVisible: Boolean,
    val redCarVisible: Boolean,
    val roadReady: Boolean
)

enum class BotDecision {
    GO,
    WAIT,
    STOP
}

class StrategyEngine {

    fun decide(
        observation: GameObservation,
        strategyMode: Int
    ): BotDecision {

        if (!observation.roadReady) {
            return BotDecision.WAIT
        }

        return when (strategyMode) {

            // Strategy 1:
            // Next lane car visible -> GO
            1 -> {
                if (observation.nextLaneCarVisible) {
                    BotDecision.GO
                } else {
                    BotDecision.WAIT
                }
            }

            // Strategy 2:
            // Red car visible -> GO
            2 -> {
                if (observation.redCarVisible) {
                    BotDecision.GO
                } else {
                    BotDecision.WAIT
                }
            }

            else -> BotDecision.STOP
        }
    }
}
