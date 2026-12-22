package com.example.androidlearning.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.androidlearning.activities.TabFragment

class ViewPagerAdapter(
    fragmentActivity: FragmentActivity,
    private val titles: List<String>
) : FragmentStateAdapter(fragmentActivity) {
    override fun createFragment(position: Int): Fragment {
        return TabFragment.newInstance(titles[position])
    }

    override fun getItemCount(): Int {
        return titles.size
    }
}