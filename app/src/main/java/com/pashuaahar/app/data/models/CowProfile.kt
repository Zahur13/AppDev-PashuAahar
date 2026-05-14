package com.pashuaahar.app.data.models

import java.io.Serializable

/**
 * Represents a cow's profile entered by the farmer.
 */
data class CowProfile(
    val breed: String,        // Jersey, HF, Desi, Gir, Sahiwal
    val ageYears: Int,
    val weightKg: Int,
    val milkYieldLiters: Double,
    val targetYieldLiters: Double
) : Serializable
