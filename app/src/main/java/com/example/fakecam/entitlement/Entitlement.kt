package com.example.fakecam.entitlement

/**
 * Represents the entitlement state known to the app.
 * In production, obtain paid entitlements from your trusted backend / billing flow.
 */
enum class Entitlement {
    FREE,
    PAID
}

enum class AppFeature {
    CAMERA_PREVIEW,
    BASIC_CAPTURE,
    BASIC_SETTINGS,
    ADVANCED_FILTERS,
    BATCH_EXPORT,
    PREMIUM_PRESETS
}
