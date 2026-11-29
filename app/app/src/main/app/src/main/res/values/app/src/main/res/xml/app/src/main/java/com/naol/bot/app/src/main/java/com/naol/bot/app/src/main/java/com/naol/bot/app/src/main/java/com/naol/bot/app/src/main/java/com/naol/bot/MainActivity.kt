
package com.naol.bot

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createInterface()
    }

    private fun createInterface() {

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
        }

        val title = TextView(this).apply {
            text = "NAOL"
            textSize = 32f
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Chicken Road Bot"
            textSize = 20f
            gravity = Gravity.CENTER
        }

        statusText = TextView(this).apply {
            text = BotState.status
            textSize = 18f
            gravity = Gravity.CENTER
        }

        val accessibilityButton = Button(this).apply {
            text = "Enable Accessibility"
            setOnClickListener {
                startActivity(
                    Intent(
                        Settings.ACTION_ACCESSIBILITY_SETTINGS
                    )
                )
            }
        }

        val overlayButton = Button(this).apply {
            text = "Allow Floating Window"

            setOnClickListener {
                if (!Settings.canDrawOverlays(
                        this@MainActivity
                    )
                ) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )

                    startActivity(intent)
                } else {
                    statusText.text =
                        "Floating window permission enabled"
                }
            }
        }

        val startButton = Button(this).apply {
            text = "START BOT"

            setOnClickListener {
                if (!BotSettings.validate()) {
                    statusText.text =
                        "Invalid bot settings"
                    return@setOnClickListener
                }

                if (!Settings.canDrawOverlays(
                        this@MainActivity
                    )
                ) {
                    statusText.text =
                        "Allow floating window first"
                    return@setOnClickListener
                }

                if (!NaolAccessibilityService.connected) {
                    statusText.text =
                        "Enable Accessibility first"
                    return@setOnClickListener
                }

                BotState.isRunning = true
                BotState.status = "Bot started"

                statusText.text = BotState.status
            }
        }

        val stopButton = Button(this).apply {
            text = "STOP BOT"

            setOnClickListener {
                BotState.isRunning = false
                BotState.status = "Bot stopped"

                statusText.text = BotState.status
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(statusText)
        layout.addView(accessibilityButton)
        layout.addView(overlayButton)
        layout.addView(startButton)
        layout.addView(stopButton)

        setContentView(layout)
    }

    override fun onResume() {
        super.onResume()

        if (::statusText.isInitialized) {
            statusText.text = BotState.status
        }
    }
}
