package com.pashuaahar.app.ui.screens

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.pashuaahar.app.R
import com.pashuaahar.app.databinding.FragmentSavingsBinding
import com.pashuaahar.app.viewmodels.RecipeViewModel

class SavingsFragment : Fragment() {

    private var _binding: FragmentSavingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RecipeViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSavingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.history.observe(viewLifecycleOwner) { list ->
            renderChart(list)

            val total = list.sum()
            binding.tvTotalSavings.text = getString(R.string.cost_value, total)
            binding.tvMonthlyEstimate.text = getString(
                R.string.cost_value,
                if (list.isNotEmpty()) (list.average() * 30) else 0.0
            )
        }
    }

    private fun renderChart(list: List<Double>) {
        val entries = list.mapIndexed { i, v -> BarEntry(i.toFloat(), v.toFloat()) }
        val dataSet = BarDataSet(entries, getString(R.string.daily_savings))
        dataSet.color = ContextCompat.getColor(requireContext(), R.color.green_primary)
        dataSet.valueTextSize = 12f

        val data = BarData(dataSet)
        data.barWidth = 0.6f

        binding.barChart.data = data
        binding.barChart.description.isEnabled = false
        binding.barChart.setFitBars(true)
        binding.barChart.axisRight.isEnabled = false
        binding.barChart.xAxis.position = XAxis.XAxisPosition.BOTTOM
        binding.barChart.xAxis.granularity = 1f
        binding.barChart.xAxis.setDrawGridLines(false)

        val labels = list.indices.map { "Day ${it + 1}" }
        binding.barChart.xAxis.valueFormatter = IndexAxisValueFormatter(labels)

        binding.barChart.invalidate()
        binding.barChart.animateY(900)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
