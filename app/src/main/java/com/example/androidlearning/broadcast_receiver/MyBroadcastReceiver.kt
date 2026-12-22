package com.example.androidlearning.broadcast_receiver

import android.bluetooth.BluetoothAdapter
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class MyBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent) {
        when (intent.action) {
            BluetoothAdapter.ACTION_STATE_CHANGED -> {
                val state = intent.getIntExtra(
                    BluetoothAdapter.EXTRA_STATE,
                    BluetoothAdapter.ERROR
                )

                when (state) {
                    BluetoothAdapter.STATE_ON ->
                        Log.d("Bluetooth", "Bluetooth ON")

                    BluetoothAdapter.STATE_OFF ->
                        Log.d("Bluetooth", "Bluetooth OFF")

                    BluetoothAdapter.STATE_TURNING_ON ->
                        Log.d("Bluetooth", "Turning ON")

                    BluetoothAdapter.STATE_TURNING_OFF ->
                        Log.d("Bluetooth", "Turning OFF")
                }
            }
        }
    }
}