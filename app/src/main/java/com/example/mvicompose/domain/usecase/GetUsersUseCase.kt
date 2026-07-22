package com.example.mvicompose.domain.usecase

import com.example.mvicompose.domain.model.User
import com.example.mvicompose.domain.repository.UserRepository
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
  private val userRepository: UserRepository
) {
    suspend operator fun invoke(): Result<List<User>> {
        return userRepository.getUsers()
    }
}