package com.anydev.floo.state

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.anydev.floo.core.data.FlooMockData
import com.anydev.floo.core.data.RentalProduct
import com.anydev.floo.core.data.UserRole

@Stable
class FlooAppState(
    initialProducts: List<RentalProduct> = FlooMockData.initialProducts,
    initialStoreInventoryIds: List<String> = FlooMockData.storeInventoryIds,
    initialLocation: String = FlooMockData.locations.first(),
    initialRole: UserRole = UserRole.RENTER,
) {
    var products by mutableStateOf(initialProducts)
        private set

    var storeInventoryIds by mutableStateOf(initialStoreInventoryIds)
        private set

    var selectedLocation by mutableStateOf(initialLocation)
        private set

    var activeRole by mutableStateOf(initialRole)
        private set

    val storeProducts: List<RentalProduct>
        get() = products.filter { it.id in storeInventoryIds }

    fun updateLocation(location: String) {
        selectedLocation = location
    }

    fun updateRole(role: UserRole) {
        activeRole = role
    }

    fun findProduct(productId: String): RentalProduct =
        products.firstOrNull { it.id == productId } ?: products.first()

    fun findProductOrNull(productId: String?): RentalProduct? =
        productId?.let { id -> products.firstOrNull { it.id == id } }

    fun saveProduct(updatedProduct: RentalProduct) {
        val exists = products.any { it.id == updatedProduct.id }
        products = if (exists) {
            products.map { if (it.id == updatedProduct.id) updatedProduct else it }
        } else {
            listOf(updatedProduct) + products
        }
        if (updatedProduct.id !in storeInventoryIds) {
            storeInventoryIds = listOf(updatedProduct.id) + storeInventoryIds
        }
    }
}

@Composable
fun rememberFlooAppState(): FlooAppState = remember { FlooAppState() }
