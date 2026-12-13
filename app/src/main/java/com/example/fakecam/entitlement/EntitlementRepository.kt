package com.example.fakecam.entitlement

import android.content.Context

/**
 * Demo local repository for selecting the app's default tier.
 *
 * IMPORTANT:
 * - This stores only the app's local edition preference/state.
 * - Do not use a client-editable preference as proof of a paid purchase.
 * - For paid access, validate purchase tokens with your trusted backend.
 */
class EntitlementRepository(context: Context) {
    private val prefs = context.applicationContext
        .getSharedPreferences("edition_preferences", Context.MODE_PRIVATE)

    fun getEdition(): Entitlement {
        // Default new installs to FREE.
        return Entitlement.FREE
    }

    fun saveEdition(edition: Entitlement) {
        // Only call this from your legitimate account/backend state flow.
        // Do not expose a UI action that grants PAID without verification.
        prefs.edit().putString(KEY_EDITION, edition.name).apply()
    }

    fun getSavedEdition(): Entitlement {
        val value = prefs.getString(KEY_EDITION, Entitlement.FREE.name)
        return runCatching { Entitlement.valueOf(value ?: Entitlement.FREE.name) }
            .getOrDefault(Entitlement.FREE)
    }

    private companion object {
        const val KEY_EDITION = "edition"
    }
}
