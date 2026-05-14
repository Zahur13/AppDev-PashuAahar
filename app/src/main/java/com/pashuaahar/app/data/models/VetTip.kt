package com.pashuaahar.app.data.models

import java.io.Serializable

/**
 * Veterinary tip (short text + optional video link).
 */
data class VetTip(
    val title: String,
    val description: String,
    val category: String,   // HYGIENE, STORAGE, FEEDING, HEALTH
    val videoUrl: String,
    val iconRes: String
) : Serializable
