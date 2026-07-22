package com.example.mvicompose.domain.repository

import com.example.mvicompose.domain.model.User

interface UserRepository {
    suspend fun getUsers(): Result<List<User>>
}