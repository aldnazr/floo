package com.anydev.floo.feature.auth.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    @SerialName("data") val `data`: Data
) {
    @Serializable
    data class Data(
        @SerialName("token") val token: String,
        @SerialName("user") val user: User
    ) {
        @Serializable
        data class User(
            @SerialName("address") val address: String,
            @SerialName("avatar_url") val avatarUrl: String,
            @SerialName("city") val city: String,
            @SerialName("created_at") val createdAt: String,
            @SerialName("email") val email: String,
            @SerialName("full_name") val fullName: String,
            @SerialName("id") val id: String,
            @SerialName("mock_wallet_balance") val mockWalletBalance: Int,
            @SerialName("phone_number") val phoneNumber: String,
            @SerialName("updated_at") val updatedAt: String
        )
    }
}