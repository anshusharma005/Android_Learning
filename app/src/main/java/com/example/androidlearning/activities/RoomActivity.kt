package com.example.androidlearning.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidlearning.adapters.RoomRecyclerAdapter
import com.example.androidlearning.application.AndroidLearningApp
import com.example.androidlearning.base.BaseActivity
import com.example.androidlearning.databinding.ActivityRoomBinding
import com.example.androidlearning.repository.RoomDbRepository
import com.example.androidlearning.room_db.UserInfoEntity
import com.example.androidlearning.view_models.RoomDbViewModel
import com.example.androidlearning.view_models.ViewModelFactory
import kotlinx.coroutines.launch
import javax.inject.Inject

class RoomActivity : BaseActivity<ActivityRoomBinding>(ActivityRoomBinding::inflate) {
    private var adapter: RoomRecyclerAdapter? = null

    @Inject
    lateinit var repository: RoomDbRepository
    private val viewModel: RoomDbViewModel by viewModels {
        ViewModelFactory {
            RoomDbViewModel(repository)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        (application as AndroidLearningApp).appComponent.inject(this)
        super.onCreate(savedInstanceState)
        setUpAdapter()
        initializeObservers()
        initClickListener()
    }

    private fun initClickListener() {
        binding.apply {
            save.setOnClickListener {
                val id = etId.text.toString().trim()
                val userName = etUsername.text.toString().trim()
                val passWord = etPassword.text.toString().trim()

                if (userName.isEmpty() || passWord.isEmpty()) {
                    Toast.makeText(
                        this@RoomActivity, "Please input text to save", Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                if (id.isNotEmpty()) {
                    val parsedId = id.toIntOrNull()
                    if (parsedId == null) {
                        Toast.makeText(
                            this@RoomActivity, "Enter a valid numeric ID", Toast.LENGTH_SHORT
                        ).show()
                        return@setOnClickListener
                    }

                    viewModel.updateUser(
                        userInfoEntity = UserInfoEntity(
                            id = parsedId, userName = userName, passWord = passWord
                        )
                    )
                } else {
                    viewModel.insertUser(
                        userInfoEntity = UserInfoEntity(
                            userName = userName, passWord = passWord
                        )
                    )
                }

                etId.text.clear()
                etUsername.text.clear()
                etPassword.text.clear()
            }
        }
    }

    private fun setUpAdapter() {
        adapter = RoomRecyclerAdapter(::onListItemClick)
        binding.recyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.recyclerView.adapter = adapter
    }

    private fun initializeObservers() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.userInfoStateflow.collect { list ->
                        adapter?.submitList(list)
                    }
                }
            }
        }
    }

    private fun onListItemClick(userInfoEntity: UserInfoEntity) {
        viewModel.deleteUserInfo(userInfoEntity)
    }
}