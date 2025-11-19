package com.stressbuddy.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stressbuddy.app.data.StressBuddyRepository
import com.stressbuddy.app.data.local.entity.SessionEntryEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ArchiveViewModel @Inject constructor(
    private val repository: StressBuddyRepository
) : ViewModel() {

    private val _entries = MutableStateFlow<List<SessionEntryEntity>>(emptyList())
    val entries: StateFlow<List<SessionEntryEntity>> = _entries.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeSessions().collect { _entries.value = it }
        }
    }
}


