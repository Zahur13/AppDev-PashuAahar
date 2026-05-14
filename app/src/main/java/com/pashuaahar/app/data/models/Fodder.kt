package com.pashuaahar.app.data.models

import java.io.Serializable

/**
 * Local fodder ingredient available to farmers.
 * proteinPercent and energyMJ are per 1 kg dry matter.
 */
data class Fodder(
    val id: String,
    val name: String,
    val nameHindi: String,
    val proteinPercent: Double, // CP%
    val energyMJ: Double,       // ME MJ/kg
    val pricePerKg: Double,     // INR
    val iconRes: String,        // drawable name
    val type: String            // GRAIN, CAKE, GREEN, DRY
) : Serializable
