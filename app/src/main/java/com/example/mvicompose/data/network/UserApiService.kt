package com.example.mvicompose.data.network

import com.example.mvicompose.data.dto.UserDto
import retrofit2.http.GET

interface UserApiService {
    @GET("users")
    suspend fun fetchUsers(): List<UserDto>
}