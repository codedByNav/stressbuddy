package com.stressbuddy.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stressbuddy.app.data.StressBuddyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val identifier: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: StressBuddyRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LoginUiState())
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    fun onIdentifierChanged(value: String) {
        _state.value = _state.value.copy(identifier = value, errorMessage = null)
    }

    fun onPasswordChanged(value: String) {
        _state.value = _state.value.copy(password = value, errorMessage = null)
    }

    fun attemptLogin() {
        val snapshot = _state.value
        if (snapshot.identifier.isBlank() || snapshot.password.isBlank()) {
            _state.value = snapshot.copy(errorMessage = "Enter email/phone and password")
            return
        }
        viewModelScope.launch {
            _state.value = snapshot.copy(isLoading = true, errorMessage = null)
            val success = repository.authenticate(snapshot.identifier.trim(), snapshot.password.trim())
            _state.value = _state.value.copy(isLoading = false, isLoggedIn = success)
            if (!success) {
                _state.value = _state.value.copy(errorMessage = "Invalid credentials. Try again.")
            }
        }
    }

    fun consumeLoggedInFlag() {
        if (_state.value.isLoggedIn) {
            _state.value = _state.value.copy(isLoggedIn = false)
        }
    }
}


