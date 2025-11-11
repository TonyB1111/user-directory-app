package com.example.userdirectory.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.example.userdirectory.domain.UserRepository
import com.example.userdirectory.data.local.UserEntity

class UserViewModel(
    private val repo: UserRepository
) : ViewModel() {

    private val query = MutableStateFlow("")

    val users: StateFlow<List<UserEntity>> = query
        .flatMapLatest { repo.search(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun onQueryChange(value: String) { query.value = value }

    init {
        viewModelScope.launch { repo.refresh() }
    }
}
