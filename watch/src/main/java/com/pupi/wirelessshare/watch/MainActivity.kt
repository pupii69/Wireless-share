package com.pupi.wirelessshare.watch

import android.Manifest
import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Bundle
import android.content.pm.PackageManager
import android.os.Build
import android.widget.TextView
import com.google.android.gms.wearable.Wearable

class MainActivity : Activity() {
    private lateinit var statusText: TextView
    private val batteryReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action != Intent.ACTION_BATTERY_CHANGED) return
            val level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
            val scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, 100).coerceAtLeast(1)
            val percent = if (level >= 0) level * 100 / scale else -1
            val status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, BatteryManager.BATTERY_STATUS_UNKNOWN)
            val plugged = intent.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0)
            val charging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                status == BatteryManager.BATTERY_STATUS_FULL
            val wireless = plugged == BatteryManager.BATTERY_PLUGGED_WIRELESS
            statusText.text = buildString {
                append("Galaxy Watch battery: ")
                append(if (percent >= 0) "$percent%" else "Unknown")
                append("\nCharging: ")
                append(if (charging) "Yes" else "No")
                append("\nWireless charging: ")
                append(if (wireless) "Yes" else "No")
                append("\n\nKeep Wireless-share open to report live status to your phone.")
            }
            sendBatteryStatus(percent, charging, wireless)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= 31 &&
            checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.BLUETOOTH_CONNECT), REQUEST_BLUETOOTH)
        }
        statusText = TextView(this).apply {
            text = "Wireless-share\nReading watch battery…"
            textSize = 17f
            setPadding(24, 32, 24, 24)
        }
        setContentView(statusText)
    }

    override fun onResume() {
        super.onResume()
        registerReceiver(batteryReceiver, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
    }

    override fun onPause() {
        unregisterReceiver(batteryReceiver)
        super.onPause()
    }

    private fun sendBatteryStatus(percent: Int, charging: Boolean, wireless: Boolean) {
        if (Build.VERSION.SDK_INT >= 31 &&
            checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED
        ) return
        val payload = "$percent,$charging,$wireless".toByteArray(Charsets.UTF_8)
        Wearable.getNodeClient(this).connectedNodes.addOnSuccessListener { nodes ->
            nodes.forEach { node ->
                Wearable.getMessageClient(this).sendMessage(node.id, BATTERY_PATH, payload)
            }
        }
    }

    companion object {
        private const val BATTERY_PATH = "/wireless-share/battery"
        private const val REQUEST_BLUETOOTH = 20
    }
}
