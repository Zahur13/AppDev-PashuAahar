package com.pashuaahar.app.data.repository

import com.pashuaahar.app.data.models.Fodder
import com.pashuaahar.app.data.models.VetTip

/**
 * Offline-first repository: holds locally-cached fodder data and tips.
 * Once loaded, the app works fully offline.
 */
object FodderRepository {

    val fodderList: List<Fodder> = listOf(
        Fodder("maize", "Maize", "मक्का", 9.0, 13.5, 22.0, "ic_maize", "GRAIN"),
        Fodder("cottonseed_cake", "Cottonseed Cake", "बिनौला खली", 24.0, 12.0, 38.0, "ic_cake", "CAKE"),
        Fodder("groundnut_cake", "Groundnut Cake", "मूंगफली खली", 45.0, 12.5, 45.0, "ic_cake", "CAKE"),
        Fodder("wheat_bran", "Wheat Bran", "गेहूं चोकर", 14.0, 10.5, 20.0, "ic_bran", "GRAIN"),
        Fodder("rice_bran", "Rice Bran", "चावल चोकर", 12.0, 10.0, 18.0, "ic_bran", "GRAIN"),
        Fodder("soybean_meal", "Soybean Meal", "सोयाबीन", 44.0, 13.0, 50.0, "ic_cake", "CAKE"),
        Fodder("green_fodder", "Berseem (Green)", "बरसीम", 18.0, 9.5, 4.0, "ic_green", "GREEN"),
        Fodder("dry_fodder", "Wheat Straw", "भूसा", 3.5, 6.5, 6.0, "ic_dry", "DRY"),
        Fodder("mineral_mix", "Mineral Mixture", "मिनरल मिक्स", 0.0, 0.0, 80.0, "ic_mineral", "GRAIN")
    )

    val vetTips: List<VetTip> = listOf(
        VetTip(
            "Clean Drinking Water",
            "Provide fresh, clean water 3-4 times a day. A cow giving 10L milk needs 50-60L water daily.",
            "HYGIENE",
            "https://www.youtube.com/results?search_query=cow+drinking+water+hygiene",
            "ic_water"
        ),
        VetTip(
            "Fodder Storage",
            "Store dry fodder in raised, ventilated areas. Avoid moisture to prevent fungus and aflatoxin.",
            "STORAGE",
            "https://www.youtube.com/results?search_query=fodder+storage+farm",
            "ic_storage"
        ),
        VetTip(
            "Feeding Schedule",
            "Feed concentrate twice daily — morning and evening. Always give green fodder before concentrate.",
            "FEEDING",
            "https://www.youtube.com/results?search_query=cattle+feeding+schedule",
            "ic_feeding"
        ),
        VetTip(
            "Shed Hygiene",
            "Clean shed twice a day. Disinfect floor weekly with lime to prevent mastitis and hoof disease.",
            "HYGIENE",
            "https://www.youtube.com/results?search_query=cow+shed+hygiene",
            "ic_shed"
        ),
        VetTip(
            "Mineral Mixture Daily",
            "Give 50-100g mineral mixture daily. It improves milk yield and reproductive health.",
            "FEEDING",
            "https://www.youtube.com/results?search_query=cattle+mineral+mixture",
            "ic_mineral"
        ),
        VetTip(
            "Deworming Schedule",
            "Deworm every 3 months. Healthy gut means more milk and less feed wastage.",
            "HEALTH",
            "https://www.youtube.com/results?search_query=cattle+deworming",
            "ic_health"
        )
    )

    /** Approx. branded market feed cost per kg (INR) for comparison. */
    const val MARKET_FEED_COST_PER_KG: Double = 32.0
}
