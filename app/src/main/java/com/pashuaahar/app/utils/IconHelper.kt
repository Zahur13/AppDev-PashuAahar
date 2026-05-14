package com.pashuaahar.app.utils

import android.content.Context

/**
 * Resolve drawable names (stored in models) to actual resource IDs.
 */
object IconHelper {
    fun getDrawableId(context: Context, name: String): Int {
        val id = context.resources.getIdentifier(name, "drawable", context.packageName)
        return if (id != 0) id else context.resources.getIdentifier("ic_maize", "drawable", context.packageName)
    }
}
