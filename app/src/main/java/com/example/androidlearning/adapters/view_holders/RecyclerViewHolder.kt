package com.example.androidlearning.adapters.view_holders

import androidx.recyclerview.widget.RecyclerView
import com.example.androidlearning.databinding.RecyclerItemViewBinding

class RecyclerViewHolder(
    private val binding: RecyclerItemViewBinding,
    private val onItemCallback: ((String)) -> Unit
) :
    RecyclerView.ViewHolder(binding.root) {

    fun onBind(name: String) {
        binding.title.text = name
        binding.title.setOnLongClickListener {
            onItemCallback(name)
            true
        }
    }

}