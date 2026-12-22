package com.example.androidlearning.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.androidlearning.adapters.view_holders.RoomDbViewHolder
import com.example.androidlearning.databinding.RoomDbItemViewBinding
import com.example.androidlearning.room_db.UserInfoEntity

class RoomRecyclerAdapter(
    private val onItemCallback: ((UserInfoEntity) -> Unit),
) :
    ListAdapter<UserInfoEntity, RoomDbViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): RoomDbViewHolder {
        val binding =
            RoomDbItemViewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RoomDbViewHolder(binding, onItemCallback)
    }

    override fun onBindViewHolder(
        holder: RoomDbViewHolder, position: Int
    ) {
        holder.onBind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<UserInfoEntity>() {
        override fun areItemsTheSame(
            oldItem: UserInfoEntity,
            newItem: UserInfoEntity
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: UserInfoEntity,
            newItem: UserInfoEntity
        ): Boolean {
            return oldItem == newItem
        }
    }
}