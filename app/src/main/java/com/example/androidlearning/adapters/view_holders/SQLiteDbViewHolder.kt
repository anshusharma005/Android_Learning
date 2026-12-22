package com.example.androidlearning.adapters.view_holders

import androidx.core.graphics.toColorInt
import androidx.recyclerview.widget.RecyclerView
import com.example.androidlearning.databinding.RecyclerItemViewBinding
import com.example.androidlearning.utils.show

class SQLiteDbViewHolder(
    private val binding: RecyclerItemViewBinding,
    private val onItemCallback: (Pair<Long, String>) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun onBind(item: Pair<Long, String>) {
        binding.title.text = item.second
        binding.title.setTextColor("#000000".toColorInt())
        binding.delete.show()
        binding.delete.setOnClickListener {
            onItemCallback(item)
        }
    }
}