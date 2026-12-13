package com.example.fakecam.entitlement

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Minimal ViewModel example. Adapt to your existing app architecture.
 */
class FreeEditionViewModel : ViewModel() {
    private val _edition = MutableStateFlow(Entitlement.FREE)
    val edition: StateFlow<Entitlement> = _edition.asStateFlow()

    fun updateFromTrustedAccountState(entitlement: Entitlement) {
        // Call only after your app's legitimate account/billing state is resolved.
        _edition.value = entitlement
    }

    fun canUse(feature: AppFeature): Boolean =
        FreeEditionPolicy.canUse(feature, _edition.value)

    fun subscriptionUiState(): SubscriptionUiState =
        SubscriptionUiState.from(_edition.value)
}
