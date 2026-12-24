package com.anydev.floo.feature.auth.data.remote

import com.anydev.floo.feature.auth.data.model.LoginRequest
import com.anydev.floo.feature.auth.data.model.LoginResponse
import retrofit2.http.GET

interface AuthApiService {
    @GET("login")
    suspend fun login(loginRequest: LoginRequest): LoginResponse
}