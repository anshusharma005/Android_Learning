package com.example.androidlearning.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.androidlearning.adapters.view_holders.SQLiteDbViewHolder
import com.example.androidlearning.databinding.RecyclerItemViewBinding

class SQLiteDbAdapter(
    private val onItemCallback: ((Pair<Long, String>) -> Unit),
) :
    ListAdapter<Pair<Long, String>, SQLiteDbViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): SQLiteDbViewHolder {
        val binding =
            RecyclerItemViewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SQLiteDbViewHolder(binding, onItemCallback)
    }

    override fun onBindViewHolder(
        holder: SQLiteDbViewHolder, position: Int
    ) {
        holder.onBind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Pair<Long, String>>() {
        override fun areItemsTheSame(
            oldItem: Pair<Long, String>,
            newItem: Pair<Long, String>
        ): Boolean {
            return oldItem.first == newItem.first
        }

        override fun areContentsTheSame(
            oldItem: Pair<Long, String>,
            newItem: Pair<Long, String>
        ): Boolean {
            return oldItem == newItem
        }
    }
}