package com.example.mvicompose.presentation

import com.example.mvicompose.domain.model.User

data class UserState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null,
)

sealed class UserIntent {
    object LoadUsers : UserIntent()
}