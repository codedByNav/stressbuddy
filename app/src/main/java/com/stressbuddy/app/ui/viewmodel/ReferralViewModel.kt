package com.stressbuddy.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stressbuddy.app.data.StressBuddyRepository
import com.stressbuddy.app.data.local.entity.ReferralRewardEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

data class ReferralUiState(
    val rewards: List<ReferralRewardEntity> = emptyList(),
    val inviteCode: String = ""
)

@HiltViewModel
class ReferralViewModel @Inject constructor(
    private val repository: StressBuddyRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ReferralUiState(inviteCode = generateCode()))
    val state: StateFlow<ReferralUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeReferralRewards().collect { rewards ->
                _state.value = _state.value.copy(rewards = rewards)
            }
        }
    }

    fun recordReferral(minutes: Int) {
        viewModelScope.launch {
            val code = generateCode()
            repository.grantReferralMinutes(minutes, code)
            _state.value = _state.value.copy(inviteCode = code)
        }
    }

    private fun generateCode(): String =
        "SB-${Random.nextInt(1000, 9999)}"
}


