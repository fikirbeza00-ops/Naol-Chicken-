
package com.naol.bot

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.util.Log

class NaolAccessibilityService :
    AccessibilityService() {

    companion object {
        private const val TAG = "NaolBot"

        @Volatile
        var connected: Boolean = false
            private set
    }

    override fun onServiceConnected() {
        super.onServiceConnected()

        connected = true
        BotState.status = "Accessibility connected"

        Log.i(TAG, "Naol accessibility connected")
    }

    override fun onAccessibilityEvent(
        event: AccessibilityEvent?
    ) {
        if (event == null) return

        if (!BotState.isRunning) return

        when (event.eventType) {

            AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED -> {
                Log.d(TAG, "Window changed")
            }

            AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED -> {
                BotState.scanCount++
            }
        }
    }

    override fun onInterrupt() {
        BotState.status = "Service interrupted"
        Log.w(TAG, "Accessibility interrupted")
    }

    override fun onDestroy() {
        connected = false
        BotState.isRunning = false

        Log.i(TAG, "Naol service destroyed")

        super.onDestroy()
    }
}
