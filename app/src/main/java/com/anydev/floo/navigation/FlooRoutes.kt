package com.anydev.floo.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface FlooRoute : NavKey

@Serializable
data object LoginRoute : FlooRoute

@Serializable
data object RegisterRoute : FlooRoute

@Serializable
data object HomeRoute : FlooRoute

@Serializable
data class ProductDetailRoute(
    val productId: String,
) : FlooRoute

@Serializable
data class CheckoutRoute(
    val productId: String,
    val rentalDays: Int,
    val dateRangeLabel: String,
    val returnDeadlineLabel: String,
) : FlooRoute

@Serializable
data class PaymentSimulationRoute(
    val productId: String,
    val rentalDays: Int,
    val dateRangeLabel: String,
    val returnDeadlineLabel: String,
    val shippingName: String,
    val shippingFee: Int,
    val invoiceId: String = "FLOO-20260518-8492",
) : FlooRoute

@Serializable
data class OrderDetailRoute(
    val invoiceId: String = "FLOO-20260518-8492",
    val productId: String = "2",
    val dateRangeLabel: String = "20–22 Mei 2026",
    val returnDeadlineLabel: String = "22 Mei, 17:00 WIB",
) : FlooRoute

@Serializable
data class ReturnClaimRoute(
    val invoiceId: String = "FLOO-20260518-8492",
    val productId: String = "2",
) : FlooRoute

@Serializable
data object OrdersRoute : FlooRoute

@Serializable
data object ChatRoute : FlooRoute

@Serializable
data object ProfileRoute : FlooRoute

@Serializable
data object SettingsRoute : FlooRoute

@Serializable
data object ChangePasswordRoute : FlooRoute

@Serializable
data object WhatsAppNumberRoute : FlooRoute

@Serializable
data object PayoutAccountRoute : FlooRoute

@Serializable
data object TermsPrivacyRoute : FlooRoute

@Serializable
data object StoreDashboardRoute : FlooRoute

@Serializable
data class ManageProductRoute(
    val productId: String? = null,
) : FlooRoute
