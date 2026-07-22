package com.example.mvicompose.data.mapper

import com.example.mvicompose.data.dto.UserDto
import com.example.mvicompose.domain.model.User

fun UserDto.toDomain() = User(id, name, email)
