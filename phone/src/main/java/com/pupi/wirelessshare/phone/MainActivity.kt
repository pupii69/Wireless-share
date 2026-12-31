package com.pupi.wirelessshare.phone

import android.app.Activity
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
        }
        content.addView(TextView(this).apply {
            text = "Wireless-share"
            textSize = 28f
        })
        content.addView(TextView(this).apply {
            text = "Phone and watch connection\n\nNext: pair your Wear OS watch, sync settings, and configure proximity and charging automations."
            textSize = 16f
            setPadding(0, 24, 0, 0)
        })
        setContentView(content)
    }
}
