package com.example.androidlearning.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.androidlearning.adapters.view_holders.RecyclerViewHolder
import com.example.androidlearning.databinding.RecyclerItemViewBinding

class RecyclerAdapter(
    private val onItemCallback: ((String) -> Unit),
) :
    ListAdapter<String, RecyclerViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): RecyclerViewHolder {
        val binding =
            RecyclerItemViewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RecyclerViewHolder(binding, onItemCallback)
    }

    override fun onBindViewHolder(
        holder: RecyclerViewHolder, position: Int
    ) {
        holder.onBind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
    }
}