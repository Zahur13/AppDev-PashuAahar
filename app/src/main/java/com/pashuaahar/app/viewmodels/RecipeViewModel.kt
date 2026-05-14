package com.pashuaahar.app.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.pashuaahar.app.data.models.CowProfile
import com.pashuaahar.app.data.models.FeedRecipe
import com.pashuaahar.app.utils.NutritionCalculator

class RecipeViewModel : ViewModel() {

    private val _profile = MutableLiveData<CowProfile?>()
    val profile: LiveData<CowProfile?> = _profile

    private val _recipe = MutableLiveData<FeedRecipe?>()
    val recipe: LiveData<FeedRecipe?> = _recipe

    /** Last 7 days of "savings" history (rolling, in-memory). */
    private val _history = MutableLiveData<MutableList<Double>>(mutableListOf())
    val history: LiveData<MutableList<Double>> = _history

    fun submitProfile(profile: CowProfile) {
        _profile.value = profile
        val recipe = NutritionCalculator.generateRecipe(profile)
        _recipe.value = recipe

        // Track savings history
        val list = _history.value ?: mutableListOf()
        list.add(recipe.savingsPerDay)
        if (list.size > 7) list.removeAt(0)
        _history.value = list
    }
}
