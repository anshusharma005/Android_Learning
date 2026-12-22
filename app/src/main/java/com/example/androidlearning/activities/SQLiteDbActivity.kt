package com.example.androidlearning.activities

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidlearning.adapters.SQLiteDbAdapter
import com.example.androidlearning.base.BaseActivity
import com.example.androidlearning.databinding.ActivitySqliteDbBinding
import com.example.androidlearning.sealed_classes.NoteEventSQLite
import com.example.androidlearning.view_models.SQLiteDBViewModel
import com.example.androidlearning.view_models.ViewModelFactory
import kotlinx.coroutines.launch

class SQLiteDbActivity : BaseActivity<ActivitySqliteDbBinding>(ActivitySqliteDbBinding::inflate) {
    private var adapter: SQLiteDbAdapter? = null
    private val viewModel: SQLiteDBViewModel by viewModels {
        ViewModelFactory { SQLiteDBViewModel(applicationContext) }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setUpRecyclerAdapter()
        initClickListeners()
        initializeObservers()
    }

    private fun initializeObservers() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.notesState.collect {
                        adapter?.submitList(it)
                    }
                }

                launch {
                    viewModel.events.collect { event ->
                        val message = when (event) {
                            is NoteEventSQLite.Deleted -> "Note Deleted"
                            is NoteEventSQLite.Error -> event.message
                            is NoteEventSQLite.Inserted -> "Note saved (#${event.rowId})"
                        }
                        Toast.makeText(this@SQLiteDbActivity, message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun initClickListeners() {
        binding.apply {
            save.setOnClickListener {
                val text = etNotes.text.toString().trim()
                if (text.isEmpty()) {
                    Toast.makeText(
                        this@SQLiteDbActivity, "Please input some text!", Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                viewModel.insertNote(text)
                etNotes.text.clear()
            }
        }
    }

    private fun setUpRecyclerAdapter() {
        adapter = SQLiteDbAdapter(::onItemCallback)
        binding.recyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.recyclerView.adapter = adapter
    }

    private fun onItemCallback(item: Pair<Long, String>) {
        Log.d("SQL", "Item: $item")
        viewModel.deleteNote(id = item.first)
    }

}