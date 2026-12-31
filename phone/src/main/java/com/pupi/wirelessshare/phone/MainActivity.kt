package com.pupi.wirelessshare.phone

import android.Manifest
import android.app.Activity
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.android.gms.wearable.Wearable

class MainActivity : Activity() {
    private lateinit var statusText: TextView
    private lateinit var watchText: TextView
    private lateinit var forceSwitch: Switch
    private val prefs by lazy { getSharedPreferences(PREFS, Context.MODE_PRIVATE) }
    private val statusReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            refreshStatus()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestRuntimePermissionsIfNeeded()
        createNotificationChannel()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 40, 28, 28)
        }
        root.addView(TextView(this).apply { text = "Wireless-share"; textSize = 28f })
        statusText = TextView(this).apply { textSize = 16f; setPadding(0, 24, 0, 12) }
        root.addView(statusText)
        watchText = TextView(this).apply { textSize = 16f; setPadding(0, 8, 0, 20) }
        root.addView(watchText)
        forceSwitch = Switch(this).apply {
            text = "Force Wireless PowerShare ON"
            textSize = 17f
            isChecked = prefs.getBoolean(KEY_FORCE_POWERSHARE, false)
            setOnCheckedChangeListener { _, enabled ->
                prefs.edit().putBoolean(KEY_FORCE_POWERSHARE, enabled).apply()
                refreshStatus()
                if (enabled) showPowerSharePrompt()
            }
        }
        root.addView(forceSwitch)
        root.addView(TextView(this).apply {
            text = "When enabled, Wireless-share prompts you to turn on Samsung Wireless PowerShare when the watch is connected. Samsung does not expose a verified public API for an ordinary app to switch the transmitter on directly."
            textSize = 13f
            setPadding(0, 12, 0, 20)
        })
        root.addView(Button(this).apply {
            text = "Open phone settings"
            setOnClickListener { startActivity(Intent(Settings.ACTION_SETTINGS)) }
        }, matchWrap())
        root.addView(Button(this).apply {
            text = "Check watch connection"
            setOnClickListener { refreshConnection() }
        }, matchWrap())
        setContentView(root)
        refreshConnection()
        refreshStatus()
    }

    override fun onResume() {
        super.onResume()
        val filter = IntentFilter(PhoneWearListenerService.ACTION_WATCH_STATUS)
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(statusReceiver, filter, Context.RECEIVER_NOT_EXPORTED)
        } else {
            @Suppress("DEPRECATION")
            registerReceiver(statusReceiver, filter)
        }
        refreshConnection()
        refreshStatus()
    }

    override fun onPause() {
        unregisterReceiver(statusReceiver)
        super.onPause()
    }

    private fun refreshConnection() {
        if (Build.VERSION.SDK_INT >= 31 &&
            checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED
        ) {
            statusText.text = "Watch connection: Bluetooth permission is needed. Allow Nearby devices permission."
            return
        }
        Wearable.getNodeClient(this).connectedNodes
            .addOnSuccessListener { nodes ->
                prefs.edit().putBoolean(KEY_WATCH_CONNECTED, nodes.isNotEmpty()).apply()
                refreshStatus()
                if (nodes.isNotEmpty() && prefs.getBoolean(KEY_FORCE_POWERSHARE, false)) showPowerSharePrompt()
            }
            .addOnFailureListener {
                statusText.text = "Watch connection: unable to check. Check Bluetooth and Google Play services."
            }
    }

    private fun refreshStatus() {
        val connected = prefs.getBoolean(KEY_WATCH_CONNECTED, false)
        statusText.text = if (connected) "Watch connection: connected" else "Watch connection: not currently connected"
        val battery = prefs.getInt(KEY_WATCH_BATTERY, -1)
        val charging = prefs.getBoolean(KEY_WATCH_CHARGING, false)
        val wireless = prefs.getBoolean(PhoneWearListenerService.KEY_WATCH_WIRELESS, false)
        watchText.text = if (battery >= 0) {
            "Galaxy Watch battery: $battery%\nCharging: ${if (charging) "Yes" else "No"}\nWireless charging: ${if (wireless) "Yes" else "No"}"
        } else {
            "Galaxy Watch battery: waiting for the watch app to report its status"
        }
    }

    private fun showPowerSharePrompt() {
        if (!prefs.getBoolean(KEY_FORCE_POWERSHARE, false)) return
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) return
        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_sys_warning)
            .setContentTitle("Enable Wireless PowerShare")
            .setContentText("Open Quick Settings, tap Wireless PowerShare, then place your Watch5 on the phone.")
            .setStyle(NotificationCompat.BigTextStyle().bigText(
                "Wireless-share cannot switch on the Note20 Ultra's PowerShare transmitter itself. Open Quick Settings, tap Wireless PowerShare, then place the Galaxy Watch5 on the back of the phone."
            ))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()
        NotificationManagerCompat.from(this).notify(NOTIFICATION_ID, notification)
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(CHANNEL_ID, "Wireless PowerShare prompts", NotificationManager.IMPORTANCE_DEFAULT)
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    private fun requestRuntimePermissionsIfNeeded() {
        val required = mutableListOf<String>()
        if (Build.VERSION.SDK_INT >= 31 &&
            checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED
        ) required.add(Manifest.permission.BLUETOOTH_CONNECT)
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) required.add(Manifest.permission.POST_NOTIFICATIONS)
        if (required.isNotEmpty()) requestPermissions(required.toTypedArray(), REQUEST_RUNTIME_PERMISSIONS)
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
    )

    companion object {
        const val PREFS = "wireless_share"
        const val KEY_FORCE_POWERSHARE = "force_powershare"
        const val KEY_WATCH_CONNECTED = "watch_connected"
        const val KEY_WATCH_BATTERY = "watch_battery"
        const val KEY_WATCH_CHARGING = "watch_charging"
        const val CHANNEL_ID = "powershare_prompts"
        const val NOTIFICATION_ID = 1001
        const val REQUEST_RUNTIME_PERMISSIONS = 10
    }
}
