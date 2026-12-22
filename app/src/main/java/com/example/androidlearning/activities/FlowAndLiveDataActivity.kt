package com.example.androidlearning.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.androidlearning.R
import com.example.androidlearning.databinding.ActivityFlowAndLiveDataBinding
import com.example.androidlearning.utils.UserPreferences
import com.example.androidlearning.view_models.FlowAndLiveDataViewModel
import kotlinx.coroutines.launch

class FlowAndLiveDataActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFlowAndLiveDataBinding
    private val viewModel: FlowAndLiveDataViewModel by viewModels<FlowAndLiveDataViewModel>()
    private val userPreferences: UserPreferences by lazy { UserPreferences(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFlowAndLiveDataBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        observeViewModel()
        initBlock()
        initClickListeners()
    }

    private fun initBlock() {
        binding.etSearch.doAfterTextChanged { text ->
            viewModel.onSearchChanged(text?.toString().orEmpty())
        }
    }

    private fun initClickListeners() {
        binding.apply {
            btnIncrement.setOnClickListener {
                viewModel.incrementLiveDataCount()
            }

            btnSavePref.setOnClickListener {
                if (etSearch.text.toString().trim().isEmpty()) {
                    Toast.makeText(
                        this@FlowAndLiveDataActivity, "Please Input in Search Field to save",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }
                lifecycleScope.launch {
                    userPreferences.saveUserName(etSearch.text.toString())
                }
            }
        }
    }

    private fun observeViewModel() {
        viewModel.getLiveData.observe(this) { count ->
            binding.tvLiveData.text = "Live Data : $count"
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    userPreferences.userName.collect { userName ->
                        binding.tvDataPref.text = userName
                    }
                }
                launch {
                    viewModel.searchResult.collect { text ->
                        binding.tvStateFlow.text = text
                    }
                }
                launch {
                    viewModel.events.collect { msg ->
                        Toast.makeText(this@FlowAndLiveDataActivity, msg, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}