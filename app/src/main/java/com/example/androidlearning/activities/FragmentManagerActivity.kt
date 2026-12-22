package com.example.androidlearning.activities

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidlearning.R
import com.example.androidlearning.databinding.ActivityFragmentManagerBinding
import com.example.androidlearning.fragments.MainFragment

private const val TAG = "AndroidLearningAppLifecycle"
class FragmentManagerActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFragmentManagerBinding
    private var onBackPressed: OnBackPressedCallback? = null
    private var backPressedTime: Long = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d(TAG,"FragmentManagerActivity: onCreate")
        binding = ActivityFragmentManagerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initBlock()
        if (savedInstanceState == null)
            loadFragment()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG,"FragmentManagerActivity: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG,"FragmentManagerActivity: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG,"FragmentManagerActivity: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG,"FragmentManagerActivity: onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG,"FragmentManagerActivity: onDestroy")
        onBackPressed = null
    }

    private fun initBlock() {
        onBackPressed = onBackPressedDispatcher.addCallback(this) {
            if (System.currentTimeMillis() - backPressedTime < 2000) {
                finish()
            } else {
                backPressedTime = System.currentTimeMillis()
                Toast.makeText(
                    this@FragmentManagerActivity, "Please press back again to exit",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun loadFragment() {
        val bundle = intent.getBundleExtra("EXTRA_BUNDLE")
        val fragmentTransaction = supportFragmentManager.beginTransaction()
        val mainFragment = MainFragment()
        mainFragment.arguments = bundle
        fragmentTransaction.replace(binding.fragmentContainer.id, mainFragment)
        fragmentTransaction.commit()
    }
}