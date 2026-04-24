package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.example.myapplication.databinding.ActivityMainBinding
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val lastName = "iakobishvili"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ორიენტაციის განსაზღვრა გვარის მიხედვით
        binding.ziLiViewPager.orientation = if (startsWithVowel(lastName)) {
            ViewPager2.ORIENTATION_HORIZONTAL
        } else {
            ViewPager2.ORIENTATION_VERTICAL
        }

        binding.ziLiViewPager.adapter = object : FragmentStateAdapter(this) {
            override fun getItemCount(): Int = 3

            override fun createFragment(position: Int): Fragment {
                return when (position) {
                    0 -> InputFragment()
                    1 -> AnalyticsFragment()
                    else -> ProfileFragment()
                }
            }
        }

        TabLayoutMediator(binding.ziLiTabLayout, binding.ziLiViewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Input"
                1 -> "Analytics"
                else -> "Profile"
            }
        }.attach()
    }
//ხმოვნევის ამოსაღებად
    private fun startsWithVowel(text: String): Boolean {
        if (text.isEmpty()) return false
        val firstChar = text[0].lowercaseChar()
        return firstChar in listOf('a', 'e', 'i', 'o', 'u')
    }
}
