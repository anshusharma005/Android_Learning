package com.example.androidlearning

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.content.ComponentName
import android.content.Intent
import android.content.IntentFilter
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidlearning.activities.FlowAndLiveDataActivity
import com.example.androidlearning.activities.FragmentManagerActivity
import com.example.androidlearning.activities.NavGraphActivity
import com.example.androidlearning.activities.PostsComposeActivity
import com.example.androidlearning.activities.RecyclerViewActivity
import com.example.androidlearning.activities.RoomActivity
import com.example.androidlearning.activities.SQLiteDbActivity
import com.example.androidlearning.activities.ViewPagerActivity
import com.example.androidlearning.activities.WorkManagerActivity
import com.example.androidlearning.broadcast_receiver.CustomBroadcastReceiver
import com.example.androidlearning.broadcast_receiver.MyBroadcastReceiver
import com.example.androidlearning.databinding.ActivityMainBinding
import com.example.androidlearning.services.MyBoundForegroundService

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var myBroadcastReceiver: MyBroadcastReceiver? = null
    private var customBroadcastReceiver: CustomBroadcastReceiver? = null
    private var boundService: MyBoundForegroundService? = null
    private var isBound = false
    private val serviceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            val binder = service as MyBoundForegroundService.LocalBinder
            boundService = binder.getService()
            isBound = true
            callServiceMethod() // called once connection is ready
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            // Called only if the service crashes/is killed unexpectedly, NOT on unbindService()
            boundService = null
            isBound = false
        }
    }
    private val requestNotificationPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            val message = if (isGranted) {
                startForegroundService()
                "granted"
            } else {
                "denied"
            }
            Toast.makeText(
                this,
                "Notification permission $message",
                Toast.LENGTH_SHORT
            ).show()
        }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        requestAppPermission()
        registerBroadcastReceiver()
    }

    override fun onStart() {
        super.onStart()
        initClickListeners()
    }

    override fun onStop() {
        super.onStop()
        if (isBound) {
            unbindService(serviceConnection)
            isBound = false
            boundService = null
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        myBroadcastReceiver?.let {
            unregisterReceiver(myBroadcastReceiver)
        }
        myBroadcastReceiver = null
        customBroadcastReceiver?.let {
            unregisterReceiver(customBroadcastReceiver)
        }
        customBroadcastReceiver = null
    }

    private fun initClickListeners() {
        binding.apply {
            fragments.setOnClickListener {
                val intent = Intent(this@MainActivity, FragmentManagerActivity::class.java)
                val bundle = Bundle()
                bundle.putString("GET_NAME", "HELLO FROM ACTIVITY")
                intent.putExtra("EXTRA_BUNDLE", bundle)
                startActivity(intent)
            }

            navigationGraph.setOnClickListener {
                startActivity(Intent(this@MainActivity, NavGraphActivity::class.java))
            }

            recyclerViewActivity.setOnClickListener {
                startActivity(Intent(this@MainActivity, RecyclerViewActivity::class.java))
            }

            viewPagerActivity.setOnClickListener {
                startActivity(Intent(this@MainActivity, ViewPagerActivity::class.java))
            }

            flowsAndLiveDataActivity.setOnClickListener {
                startActivity(Intent(this@MainActivity, FlowAndLiveDataActivity::class.java))
            }

            sqliteActivity.setOnClickListener {
                startActivity(Intent(this@MainActivity, SQLiteDbActivity::class.java))
            }

            roomActivity.setOnClickListener {
                startActivity(Intent(this@MainActivity, RoomActivity::class.java))
            }

            workActivity.setOnClickListener {
                startActivity(Intent(this@MainActivity, WorkManagerActivity::class.java))
            }

            retrofitActivity.setOnClickListener {
                startActivity(Intent(this@MainActivity, PostsComposeActivity::class.java))
            }
        }
    }

    private fun registerBroadcastReceiver() {
        myBroadcastReceiver = MyBroadcastReceiver()
        val intentFilter = IntentFilter(BluetoothAdapter.ACTION_STATE_CHANGED)
        ContextCompat.registerReceiver(
            this, myBroadcastReceiver, intentFilter, ContextCompat.RECEIVER_EXPORTED
        )
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private fun requestAppPermission() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            startForegroundService()
            return
        }
        requestNotificationPermission.launch(
            Manifest.permission.POST_NOTIFICATIONS
        )
    }

    private fun startForegroundService() {
        Intent(this, MyBoundForegroundService::class.java).also { intent ->
            bindService(intent, serviceConnection, BIND_AUTO_CREATE)
        }
    }

    private fun callServiceMethod() {
        if (isBound) {
            val msg = boundService?.getServiceMessage()
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }
    }
}