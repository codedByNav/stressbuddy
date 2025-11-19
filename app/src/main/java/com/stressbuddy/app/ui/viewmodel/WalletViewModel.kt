package com.stressbuddy.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stressbuddy.app.data.MinutePlan
import com.stressbuddy.app.data.PlanType
import com.stressbuddy.app.data.StressBuddyRepository
import com.stressbuddy.app.data.local.entity.MinuteLedgerEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class WalletUiState(
    val ledger: MinuteLedgerEntity? = null,
    val plans: List<MinutePlan> = emptyList()
)

@HiltViewModel
class WalletViewModel @Inject constructor(
    private val repository: StressBuddyRepository
) : ViewModel() {

    private val _state = MutableStateFlow(WalletUiState(plans = repository.getMinutePlans()))
    val state: StateFlow<WalletUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeLedger().collect { ledger ->
                _state.value = _state.value.copy(ledger = ledger)
            }
        }
    }

    fun subscriptionHighlight(): MinutePlan? =
        _state.value.plans.firstOrNull { it.type == PlanType.SUBSCRIPTION }
}


