package com.example.fakecam.entitlement

data class SubscriptionUiState(
    val editionLabel: String,
    val showUpgradeCallToAction: Boolean,
    val showRestorePurchases: Boolean
) {
    companion object {
        fun from(entitlement: Entitlement): SubscriptionUiState =
            SubscriptionUiState(
                editionLabel = FreeEditionPolicy.displayName(entitlement),
                showUpgradeCallToAction = entitlement == Entitlement.FREE,
                showRestorePurchases = true
            )
    }
}
