package com.example.fakecam.entitlement

/**
 * Explicit feature policy for your own app's Free Edition.
 *
 * Edit FREE_FEATURES to match the features your product owner intends to include
 * in the free tier. This is not a mechanism for bypassing another app's license.
 */
object FreeEditionPolicy {
    val FREE_FEATURES: Set<AppFeature> = setOf(
        AppFeature.CAMERA_PREVIEW,
        AppFeature.BASIC_CAPTURE,
        AppFeature.BASIC_SETTINGS
    )

    fun canUse(feature: AppFeature, entitlement: Entitlement): Boolean {
        return entitlement == Entitlement.PAID || feature in FREE_FEATURES
    }

    fun displayName(entitlement: Entitlement): String =
        when (entitlement) {
            Entitlement.FREE -> "Free Edition"
            Entitlement.PAID -> "Premium"
        }
}
