package com.anydev.floo.feature.home.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductResponse(
    @SerialName("data") val data: List<Data>,
    @SerialName("meta") val meta: Meta
) {
    @Serializable
    data class Data(
        @SerialName("category_id") val categoryId: String,
        @SerialName("created_at") val createdAt: String,
        @SerialName("deposit_amount") val depositAmount: Int,
        @SerialName("description") val description: String,
        @SerialName("id") val id: String,
        @SerialName("images_json") val imagesJson: List<String>? = null,
        @SerialName("is_active") val isActive: Boolean,
        @SerialName("late_fee_per_hour") val lateFeePerHour: Int,
        @SerialName("owner_id") val ownerId: String,
        @SerialName("price_per_day") val pricePerDay: Int,
        @SerialName("terms_and_conditions") val termsAndConditions: String,
        @SerialName("title") val title: String,
        @SerialName("updated_at") val updatedAt: String
    )

    @Serializable
    data class Meta(
        @SerialName("limit") val limit: Int,
        @SerialName("page") val page: Int,
        @SerialName("total") val total: Int
    )
}