package com.stressbuddy.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stressbuddy.app.data.StressBuddyRepository
import com.stressbuddy.app.data.local.entity.MinuteLedgerEntity
import com.stressbuddy.app.data.local.entity.SessionEntryEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

data class SessionUiState(
    val ledger: MinuteLedgerEntity? = null,
    val sessions: List<SessionEntryEntity> = emptyList(),
    val motivationalHint: String = "Breathe. Get clear. Then act."
)

@HiltViewModel
class SessionViewModel @Inject constructor(
    private val repository: StressBuddyRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SessionUiState())
    val state: StateFlow<SessionUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                repository.observeLedger(),
                repository.observeSessions()
            ) { ledger, sessions ->
                SessionUiState(
                    ledger = ledger,
                    sessions = sessions,
                    motivationalHint = when {
                        (ledger?.totalMinutes ?: 0) <= 2 -> "Low minutes. Head to Wallet to top up."
                        sessions.isEmpty() -> "Start your first voice unload."
                        else -> "Momentum matters. Keep the streak."
                    }
                )
            }.collect { uiState -> _state.value = uiState }
        }
    }
}


