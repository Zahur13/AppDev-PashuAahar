package com.pashuaahar.app.utils

import com.pashuaahar.app.data.models.CowProfile
import com.pashuaahar.app.data.models.FeedRecipe
import com.pashuaahar.app.data.models.Fodder
import com.pashuaahar.app.data.models.RecipeItem
import com.pashuaahar.app.data.repository.FodderRepository
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * Core nutrition math.
 *
 * Rule of thumb (NRC / ICAR-NDRI guidelines, simplified):
 *  - Maintenance Dry Matter (DM):     ~ 1.5 kg per 100 kg body weight
 *  - Maintenance Crude Protein (CP):  ~ 70 g per 100 kg body weight
 *  - Maintenance Energy (ME):         ~ 0.5 MJ per kg body weight
 *  - Per litre milk: +85 g CP and +5.0 MJ ME (jersey/desi-corrected)
 *
 * The recipe selects local fodders to meet the targets at the lowest cost.
 */
object NutritionCalculator {

    fun generateRecipe(profile: CowProfile): FeedRecipe {
        // 1. Calculate daily nutrient requirements
        val weight = profile.weightKg
        val targetMilk = profile.targetYieldLiters

        val breedFactor = when (profile.breed.uppercase()) {
            "JERSEY"   -> 1.00
            "HF"       -> 1.10
            "GIR"      -> 0.95
            "SAHIWAL"  -> 0.95
            "DESI"     -> 0.90
            else       -> 1.00
        }

        // grams of crude protein needed per day
        val cpRequired = (0.70 * weight) + (85.0 * targetMilk * breedFactor)
        // MJ of metabolizable energy needed per day
        val meRequired = (0.50 * weight) + (5.0 * targetMilk * breedFactor)
        // total dry matter intake (kg)
        val dmRequired = (0.015 * weight) + (0.40 * targetMilk)

        // 2. Build a balanced ration using a simple greedy + Pearson square style allocation
        val items = buildBalancedRation(cpRequired, meRequired, dmRequired)

        // 3. Aggregate stats
        val totalKg = items.sumOf { it.quantityKg }
        val totalProteinGrams = items.sumOf { it.quantityKg * it.fodder.proteinPercent * 10 }
        val totalEnergy = items.sumOf { it.quantityKg * it.fodder.energyMJ }
        val totalCost = items.sumOf { it.cost }

        val marketCost = totalKg * FodderRepository.MARKET_FEED_COST_PER_KG
        val savings = max(0.0, marketCost - totalCost)

        val avgProteinPercent = if (totalKg > 0) (totalProteinGrams / 10.0) / totalKg else 0.0

        return FeedRecipe(
            items = items,
            totalProteinPercent = round1(avgProteinPercent),
            totalEnergyMJ = round1(totalEnergy),
            totalCost = round1(totalCost),
            marketCost = round1(marketCost),
            savingsPerDay = round1(savings)
        )
    }

    /**
     * Build a ration by allocating quantities to each available fodder type.
     * Strategy: pick high-protein cake + cheap energy grain + cheap roughage,
     * then scale to meet DM target.
     */
    private fun buildBalancedRation(
        cpRequired: Double,
        meRequired: Double,
        dmRequired: Double
    ): List<RecipeItem> {

        val all = FodderRepository.fodderList
        val maize         = all.first { it.id == "maize" }
        val wheatBran     = all.first { it.id == "wheat_bran" }
        val cottonseed    = all.first { it.id == "cottonseed_cake" }
        val groundnut     = all.first { it.id == "groundnut_cake" }
        val green         = all.first { it.id == "green_fodder" }
        val dry           = all.first { it.id == "dry_fodder" }
        val mineral       = all.first { it.id == "mineral_mix" }

        // Roughage covers ~55% of DM, concentrate ~45% of DM
        val concentrateDM = dmRequired * 0.45
        val roughageDM    = dmRequired * 0.55

        // Roughage split: 60% green, 40% dry
        val greenKg = round1(roughageDM * 0.60 / 0.20) // green has ~20% DM (fresh)
        val dryKg   = round1(roughageDM * 0.40 / 0.90) // dry has ~90% DM

        // Concentrate: target CP% in concentrate ~ 18-20% for high yielders
        // Use Pearson square style: mix maize (9% CP) with cottonseed cake (24% CP)
        // Add wheat bran for fiber and groundnut cake for boost when target is high.
        val targetConcCP = 18.0
        // Pearson square between maize (9) and cottonseed (24): proportions
        val cottonseedShare = (targetConcCP - maize.proteinPercent) /
                              (cottonseed.proteinPercent - maize.proteinPercent) // 0..1
        val maizeShare      = 1.0 - cottonseedShare

        // Need higher protein? Add groundnut cake as supplement
        var cottonseedKg = round1(concentrateDM * cottonseedShare * 0.70)
        var maizeKg      = round1(concentrateDM * maizeShare * 0.70)
        var wheatBranKg  = round1(concentrateDM * 0.20)
        var groundnutKg  = round1(concentrateDM * 0.10)

        // Adjust if CP requirement is very high (high-yield cow)
        val tentativeCP = (maizeKg * maize.proteinPercent +
                cottonseedKg * cottonseed.proteinPercent +
                wheatBranKg * wheatBran.proteinPercent +
                groundnutKg * groundnut.proteinPercent +
                greenKg * green.proteinPercent +
                dryKg * dry.proteinPercent) * 10  // grams

        if (tentativeCP < cpRequired) {
            val deficit = cpRequired - tentativeCP // grams
            val extraGroundnut = (deficit / (groundnut.proteinPercent * 10.0))
            groundnutKg = round1(groundnutKg + extraGroundnut)
        }

        // Mineral mix is fixed: ~80g per cow
        val mineralKg = 0.08

        val items = mutableListOf<RecipeItem>()
        if (maizeKg > 0)      items += RecipeItem(maize, maizeKg)
        if (cottonseedKg > 0) items += RecipeItem(cottonseed, cottonseedKg)
        if (wheatBranKg > 0)  items += RecipeItem(wheatBran, wheatBranKg)
        if (groundnutKg > 0)  items += RecipeItem(groundnut, groundnutKg)
        if (greenKg > 0)      items += RecipeItem(green, greenKg)
        if (dryKg > 0)        items += RecipeItem(dry, dryKg)
        items += RecipeItem(mineral, mineralKg)

        return items
    }

    fun round1(d: Double): Double = (d * 10).roundToInt() / 10.0
}
