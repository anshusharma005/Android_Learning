package com.example.androidlearning.adapters.view_holders

import androidx.recyclerview.widget.RecyclerView
import com.example.androidlearning.databinding.RoomDbItemViewBinding
import com.example.androidlearning.room_db.UserInfoEntity


class RoomDbViewHolder(
    private val binding: RoomDbItemViewBinding,
    private val onItemCallback: ((UserInfoEntity) -> Unit),
) :
    RecyclerView.ViewHolder(binding.root) {

    fun onBind(model: UserInfoEntity) {
        binding.apply {
            id.text = model.id.toString()
            userName.text = model.userName
            password.text = model.passWord

            delete.setOnClickListener {
                onItemCallback(model)
            }
        }
    }

}