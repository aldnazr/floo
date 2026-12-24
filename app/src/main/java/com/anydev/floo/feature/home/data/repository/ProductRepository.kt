package com.anydev.floo.feature.home.data.repository

import com.anydev.floo.feature.home.data.remote.ProductApiService
import jakarta.inject.Inject

class ProductRepository @Inject constructor(val apiService: ProductApiService) {
    suspend fun listProduct() = runCatching { apiService.listProduct() }
}