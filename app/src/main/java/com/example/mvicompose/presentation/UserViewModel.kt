package com.example.mvicompose.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvicompose.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
): ViewModel() {

    private val _state = MutableStateFlow(UserState())
    val state: StateFlow<UserState> = _state.asStateFlow()

    fun processIntent(intent: UserIntent) {
        when (intent) {
            UserIntent.LoadUsers -> loadUsers()
        }
    }

    private fun loadUsers() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            Timber.d("Bắt đầu load users...") // Timber log

            val result = getUsersUseCase()
            result.onSuccess { users ->
                Timber.d("Load thành công ${users.size} users")
                _state.value = _state.value.copy(isLoading = false, users = users)
            }
            result.onFailure { error ->
                Timber.e("Load thất bại: ${error.message}")
                _state.value = _state.value.copy(isLoading = false, error = error.message)
            }
        }
    }
}