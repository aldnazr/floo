package com.anydev.floo.feature.home.data.remote

import com.anydev.floo.feature.home.data.model.ProductResponse
import retrofit2.http.GET

interface ProductApiService {
    @GET("products")
    suspend fun listProduct(): ProductResponse
}