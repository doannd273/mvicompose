package com.example.mvicompose.data.repository

import com.example.mvicompose.data.mapper.toDomain
import com.example.mvicompose.data.network.UserApiService
import com.example.mvicompose.domain.model.User
import com.example.mvicompose.domain.repository.UserRepository
import timber.log.Timber
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val apiService: UserApiService
): UserRepository {
    override suspend fun getUsers(): Result<List<User>> {
        return try {
            val response = apiService.fetchUsers()
            Result.success(response.map { it.toDomain() })
        } catch (e: Exception) {
            Timber.e(e, "Lỗi khi gọi API getUsers")
            Result.failure(e)
        }
    }
}
