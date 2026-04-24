package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResultListener
import androidx.viewpager2.widget.ViewPager2
import com.example.myapplication.databinding.FragmentAnalyticsBinding

class AnalyticsFragment : Fragment() {
    
    private var _binding: FragmentAnalyticsBinding? = null
    private val binding get() = _binding!!

    private val name = "zura"
    private val lastName = "iakobishvili"
    private val birthDate = 6
    //ინგლისური ასოების გამო გვარში 11ის ნაცვლად 12 სიმბოლო იქნება(sh)
    private val kValue = (name.length + lastName.length) / birthDate.toDouble()
    private val wealthManager = WealthManager(kValue)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnalyticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setFragmentResultListener("wealth_data") { _, bundle ->
            val income = bundle.getDouble("income")
            val expenses = bundle.getDouble("expenses")
            val savings = wealthManager.calculateSavings(income, expenses)
            val savingsFormatted = String.format("%.2f", savings)
            
            binding.ziLiTvResult.text = "შემოსავალი: $income $\nხარჯები: $expenses $\n\nK კოეფიციენტი: $kValue\n" +
                    "საბოლოო დანაზოგი:\n$savingsFormatted $"
        }

        binding.ziLiBtnGoToProfileFromAnalytics.setOnClickListener {
            val viewPager = activity?.findViewById<ViewPager2>(R.id.zi_li_view_pager)
            viewPager?.currentItem = 2
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
