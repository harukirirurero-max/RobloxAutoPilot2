package com.example.robloxautopilot

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
        }

        val title = TextView(this).apply {
            text = "RobloxAutoPilot"
            textSize = 24f
        }

        val button = Button(this).apply {
            text = "OFF"
            setOnClickListener {
                text = if (text == "OFF") "ON" else "OFF"
            }
        }

        layout.addView(title)
        layout.addView(button)
        setContentView(layout)
    }
}
