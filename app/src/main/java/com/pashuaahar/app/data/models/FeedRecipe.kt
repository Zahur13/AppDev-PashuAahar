package com.pashuaahar.app.data.models

import java.io.Serializable

/**
 * Recipe item: how much of which fodder to mix.
 */
data class RecipeItem(
    val fodder: Fodder,
    val quantityKg: Double
) : Serializable {
    val cost: Double get() = quantityKg * fodder.pricePerKg
}

/**
 * Final feed recipe generated for a cow.
 */
data class FeedRecipe(
    val items: List<RecipeItem>,
    val totalProteinPercent: Double,
    val totalEnergyMJ: Double,
    val totalCost: Double,
    val marketCost: Double,
    val savingsPerDay: Double
) : Serializable
