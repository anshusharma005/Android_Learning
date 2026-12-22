package com.example.androidlearning.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidlearning.R
import com.example.androidlearning.adapters.RecyclerAdapter
import com.example.androidlearning.databinding.ActivityRecyclerViewBinding

class RecyclerViewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRecyclerViewBinding
    private var recyclerAdapter: RecyclerAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRecyclerViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onStart() {
        super.onStart()
        initBlock()
    }

    private fun initBlock() {
        setUpRecyclerAdapter()
    }

    private fun setUpRecyclerAdapter() {
        val list = List(70) { i -> "Anshu #$i" }
        recyclerAdapter = RecyclerAdapter(onItemCallback = ::onItemCallbackRecyclerView)
        binding.recyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.recyclerView.adapter = recyclerAdapter
        recyclerAdapter?.submitList(list)
    }

    private fun onItemCallbackRecyclerView(name: String) {
        Toast.makeText(this, name, Toast.LENGTH_SHORT).show()
        val list = List(70) { i -> "Anshu #$i" }.filterIndexed { index, _ -> index % 2 == 0 }
        recyclerAdapter?.submitList(list)
    }
}