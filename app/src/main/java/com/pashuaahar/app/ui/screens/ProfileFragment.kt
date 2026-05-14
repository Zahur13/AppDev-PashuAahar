package com.pashuaahar.app.ui.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.pashuaahar.app.R
import com.pashuaahar.app.data.models.CowProfile
import com.pashuaahar.app.databinding.FragmentProfileBinding
import com.pashuaahar.app.viewmodels.RecipeViewModel

/**
 * Stepper-style data entry: Breed -> Age/Weight -> Yield target.
 * Each "Next" button validates and moves to the next step.
 */
class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RecipeViewModel by activityViewModels()

    private var currentStep = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val breeds = listOf("Jersey", "HF", "Gir", "Sahiwal", "Desi")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, breeds)
        binding.spinnerBreed.adapter = adapter

        showStep(0)

        binding.btnNext1.setOnClickListener { showStep(1) }
        binding.btnBack2.setOnClickListener { showStep(0) }

        binding.btnNext2.setOnClickListener {
            val ageStr = binding.etAge.text?.toString().orEmpty()
            val weightStr = binding.etWeight.text?.toString().orEmpty()
            if (ageStr.isBlank() || weightStr.isBlank()) {
                Toast.makeText(requireContext(), R.string.fill_all_fields, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            showStep(2)
        }
        binding.btnBack3.setOnClickListener { showStep(1) }

        binding.btnGenerate.setOnClickListener { onGenerate() }
    }

    private fun showStep(step: Int) {
        currentStep = step
        binding.step1.visibility = if (step == 0) View.VISIBLE else View.GONE
        binding.step2.visibility = if (step == 1) View.VISIBLE else View.GONE
        binding.step3.visibility = if (step == 2) View.VISIBLE else View.GONE
        binding.tvStepIndicator.text = getString(R.string.step_indicator, step + 1, 3)
    }

    private fun onGenerate() {
        try {
            val breed = binding.spinnerBreed.selectedItem?.toString() ?: "Jersey"
            val age = binding.etAge.text.toString().toInt()
            val weight = binding.etWeight.text.toString().toInt()
            val current = binding.etCurrentYield.text.toString().toDouble()
            val target = binding.etTargetYield.text.toString().toDouble()

            if (weight !in 50..1000 || current < 0 || target <= 0) {
                Toast.makeText(requireContext(), R.string.invalid_input, Toast.LENGTH_SHORT).show()
                return
            }

            val profile = CowProfile(breed, age, weight, current, target)
            viewModel.submitProfile(profile)
            findNavController().navigate(R.id.action_profile_to_recipe)
        } catch (e: Exception) {
            Toast.makeText(requireContext(), R.string.invalid_input, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
