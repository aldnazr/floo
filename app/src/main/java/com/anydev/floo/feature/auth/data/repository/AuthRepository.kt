package com.anydev.floo.feature.auth.data.repository

import com.anydev.floo.feature.auth.data.model.LoginRequest
import com.anydev.floo.feature.auth.data.remote.AuthApiService
import jakarta.inject.Inject

class AuthRepository @Inject constructor(val apiService: AuthApiService) {
    suspend fun login(loginRequest: LoginRequest) =
        runCatching {
            apiService.login(loginRequest)
        }
}