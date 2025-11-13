package com.example.userdirectory.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.example.userdirectory.domain.UserRepository
import com.example.userdirectory.data.local.UserEntity

sealed interface RefreshState {
    data object Idle : RefreshState
    data object Loading : RefreshState
    data object Success : RefreshState
    data class Error(val message: String? = null) : RefreshState
}

class UserViewModel(
    private val repo: UserRepository
) : ViewModel() {

    private val query = MutableStateFlow("")

    val users: StateFlow<List<UserEntity>> = query
        .flatMapLatest { repo.search(it) }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    private val _refreshState = MutableStateFlow<RefreshState>(RefreshState.Idle)
    val refreshState: StateFlow<RefreshState> = _refreshState

    init {
        viewModelScope.launch {
            _refreshState.value = RefreshState.Loading
            val result = runCatching { repo.refresh() }
            _refreshState.value = if (result.isSuccess) {
                RefreshState.Success
            } else {
                RefreshState.Error()
            }
        }
    }

    fun onQueryChange(value: String) {
        query.value = value
    }
}
