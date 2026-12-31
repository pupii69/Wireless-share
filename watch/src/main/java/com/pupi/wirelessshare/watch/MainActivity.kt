package com.pupi.wirelessshare.watch

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply {
            text = "Wireless-share\n\nWatch companion ready.\n\nBattery and charging monitoring will be added next."
            textSize = 16f
            setPadding(24, 32, 24, 24)
        })
    }
}
