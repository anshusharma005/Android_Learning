package com.example.androidlearning.broadcast_receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.androidlearning.utils.Constants

class CustomBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent) {
        when (intent.action) {
            Constants.CUSTOM_BROADCAST_EVENT -> {
                Log.d(
                    "CustomBroadcastReceiver", "Received : ${
                        intent.getStringExtra(
                            Constants.CUSTOM_BROADCAST_EXTRA_MESSAGE
                        )
                    }"
                )
            }
        }
    }
}