package com.pupi.wirelessshare.phone

import android.content.Intent
import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.Node
import com.google.android.gms.wearable.WearableListenerService

class PhoneWearListenerService : WearableListenerService() {
    override fun onMessageReceived(messageEvent: MessageEvent) {
        if (messageEvent.path != BATTERY_PATH) return
        val values = String(messageEvent.data, Charsets.UTF_8).split(",")
        if (values.size != 3) return

        val battery = values[0].toIntOrNull() ?: return
        val charging = values[1].toBooleanStrictOrNull() ?: return
        // Keep the latest wireless flag available for the UI and future automation.
        val wireless = values[2].toBooleanStrictOrNull() ?: return
        getSharedPreferences(MainActivity.PREFS, MODE_PRIVATE).edit()
            .putInt(MainActivity.KEY_WATCH_BATTERY, battery)
            .putBoolean(MainActivity.KEY_WATCH_CHARGING, charging)
            .putBoolean(KEY_WATCH_WIRELESS, wireless)
            .apply()
        sendBroadcast(Intent(ACTION_WATCH_STATUS).setPackage(packageName))
    }

    override fun onPeerConnected(peer: Node) {
        getSharedPreferences(MainActivity.PREFS, MODE_PRIVATE).edit()
            .putBoolean(MainActivity.KEY_WATCH_CONNECTED, true).apply()
        sendBroadcast(Intent(ACTION_WATCH_STATUS).setPackage(packageName))
    }

    override fun onPeerDisconnected(peer: Node) {
        getSharedPreferences(MainActivity.PREFS, MODE_PRIVATE).edit()
            .putBoolean(MainActivity.KEY_WATCH_CONNECTED, false).apply()
        sendBroadcast(Intent(ACTION_WATCH_STATUS).setPackage(packageName))
    }

    companion object {
        const val BATTERY_PATH = "/wireless-share/battery"
        const val ACTION_WATCH_STATUS = "com.pupi.wirelessshare.WATCH_STATUS"
        const val KEY_WATCH_WIRELESS = "watch_wireless_charging"
    }
}
