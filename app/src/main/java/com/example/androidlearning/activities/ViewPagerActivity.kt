package com.example.androidlearning.activities

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.androidlearning.R
import com.example.androidlearning.adapters.ViewPagerAdapter
import com.example.androidlearning.databinding.ActivityViewPagerBinding
import com.google.android.material.tabs.TabLayoutMediator
import com.example.androidlearning.databinding.TabLayoutItemBinding

class ViewPagerActivity : AppCompatActivity() {
    private lateinit var binding: ActivityViewPagerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityViewPagerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setUpViewPager()
    }

    private fun setUpViewPager() {
        val titles = listOf("Chats", "Status", "Calls")
        binding.viewPager.adapter = ViewPagerAdapter(this, titles)

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            val tabBinding = TabLayoutItemBinding.inflate(layoutInflater)
            tabBinding.tabTitle.text = titles[position]
            tab.customView = tabBinding.root
        }.attach()
    }
}

class TabFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = TextView(requireContext()).apply {
        gravity = Gravity.CENTER
        textSize = 22f
        text = arguments?.getString(ARG_TITLE)
    }

    companion object {
        private const val ARG_TITLE = "title"
        fun newInstance(title: String) = TabFragment().apply {
            arguments = Bundle().apply { putString(ARG_TITLE, title) }
        }
    }
}