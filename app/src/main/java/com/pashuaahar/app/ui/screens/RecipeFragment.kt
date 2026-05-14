package com.pashuaahar.app.ui.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.pashuaahar.app.R
import com.pashuaahar.app.databinding.FragmentRecipeBinding
import com.pashuaahar.app.ui.adapters.RecipeAdapter
import com.pashuaahar.app.viewmodels.RecipeViewModel

class RecipeFragment : Fragment() {

    private var _binding: FragmentRecipeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RecipeViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecipeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvRecipe.layoutManager = LinearLayoutManager(requireContext())

        viewModel.recipe.observe(viewLifecycleOwner) { recipe ->
            if (recipe == null) return@observe
            binding.rvRecipe.adapter = RecipeAdapter(recipe.items)

            binding.tvProtein.text = getString(R.string.protein_value, recipe.totalProteinPercent)
            binding.tvEnergy.text = getString(R.string.energy_value, recipe.totalEnergyMJ)
            binding.tvHomeCost.text = getString(R.string.cost_value, recipe.totalCost)
            binding.tvMarketCost.text = getString(R.string.cost_value, recipe.marketCost)
            binding.tvSavings.text = getString(R.string.cost_value, recipe.savingsPerDay)
        }

        viewModel.profile.observe(viewLifecycleOwner) { profile ->
            if (profile == null) return@observe
            binding.tvProfileSummary.text = getString(
                R.string.profile_summary,
                profile.breed, profile.weightKg, profile.targetYieldLiters
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
