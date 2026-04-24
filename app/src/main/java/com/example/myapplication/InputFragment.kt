package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResult
import androidx.viewpager2.widget.ViewPager2
import com.example.myapplication.databinding.FragmentInputBinding

class InputFragment : Fragment() {

    private var _binding: FragmentInputBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInputBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.ziBtnSave.setOnClickListener {
            val incomeStr = binding.ziEtIncome.text.toString()
            val expensesStr = binding.ziEtExpenses.text.toString()

            var hasError = false
            if (incomeStr.isEmpty()) {
                binding.ziEtIncome.error = "შეიყვანეთ შემოსავალი"
                hasError = true
            }
            if (expensesStr.isEmpty()) {
                binding.ziEtExpenses.error = "შეიყვანეთ ხარჯი"
                hasError = true
            }

            if (!hasError) {
                // მონაცემების გაგზავნა Fragment Result API-თ
                val result = Bundle().apply {
                    putDouble("income", incomeStr.toDouble())
                    putDouble("expenses", expensesStr.toDouble())
                }
                setFragmentResult("wealth_data", result)
                
                Toast.makeText(requireContext(), "მონაცემები გაიგზავნა!", Toast.LENGTH_SHORT).show()
                
                val viewPager = activity?.findViewById<ViewPager2>(R.id.zi_view_pager)
                viewPager?.currentItem = 1
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
