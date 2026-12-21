package com.anydev.floo.navigation

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.anydev.floo.data.UserRole
import com.anydev.floo.state.FlooAppState
import com.anydev.floo.state.rememberFlooAppState
import com.anydev.floo.ui.components.FlooBottomTab
import com.anydev.floo.ui.screens.ChatInboxScreen
import com.anydev.floo.ui.screens.CheckoutScreen
import com.anydev.floo.ui.screens.HomeDiscoveryScreen
import com.anydev.floo.ui.screens.LoginScreen
import com.anydev.floo.ui.screens.ManageProductScreen
import com.anydev.floo.ui.screens.OrderDetailScreen
import com.anydev.floo.ui.screens.PaymentSimulationScreen
import com.anydev.floo.ui.screens.ProductDetailScreen
import com.anydev.floo.ui.screens.ProfileSwitchRoleScreen
import com.anydev.floo.ui.screens.RegisterScreen
import com.anydev.floo.ui.screens.ReturnClaimScreen
import com.anydev.floo.ui.screens.StoreDashboardScreen

@Composable
fun FlooNavHost(
    appState: FlooAppState = rememberFlooAppState(),
) {
    val backStack = rememberNavBackStack(HomeRoute)

    fun navigateTopTab(tab: FlooBottomTab) {
        backStack.navigateTopTab(tab)
    }

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        transitionSpec = {
            ContentTransform(
                targetContentEnter = fadeIn(tween(220)) + slideInHorizontally(tween(220)) { it / 8 },
                initialContentExit = fadeOut(tween(150)),
            )
        },
        popTransitionSpec = {
            fadeIn(tween(180)) togetherWith
                    (fadeOut(tween(150)) + slideOutHorizontally(tween(180)) { it / 8 })
        },
        entryProvider = entryProvider {
            entry<LoginRoute> {
                LoginScreen(
                    onLoginSuccess = {
                        backStack.clearAndNavigateTo(HomeRoute)
                    },
                    onNavigateToRegister = {
                        backStack.add(RegisterRoute)
                    },
                )
            }

            entry<RegisterRoute> {
                RegisterScreen(
                    onBack = { backStack.removeLastOrNull() },
                    onRegisterSuccess = {
                        backStack.clearAndNavigateTo(HomeRoute)
                    },
                )
            }

            entry<HomeRoute> {
                HomeDiscoveryScreen(
                    products = appState.products,
                    selectedLocation = appState.selectedLocation,
                    onLocationChange = appState::updateLocation,
                    onProductClick = { productId ->
                        backStack.add(ProductDetailRoute(productId = productId))
                    },
                    onTabSelected = ::navigateTopTab,
                )
            }

            entry<ProductDetailRoute> { route ->
                val product = appState.findProduct(route.productId)
                ProductDetailScreen(
                    product = product,
                    onBack = { backStack.removeLastOrNull() },
                    onRentNow = { rentalDays, dateRangeLabel, returnDeadlineLabel ->
                        backStack.add(
                            CheckoutRoute(
                                productId = product.id,
                                rentalDays = rentalDays,
                                dateRangeLabel = dateRangeLabel,
                                returnDeadlineLabel = returnDeadlineLabel,
                            ),
                        )
                    },
                )
            }

            entry<CheckoutRoute> { route ->
                val product = appState.findProduct(route.productId)
                CheckoutScreen(
                    product = product,
                    rentalDays = route.rentalDays,
                    dateRangeLabel = route.dateRangeLabel,
                    returnDeadlineLabel = route.returnDeadlineLabel,
                    onBack = { backStack.removeLastOrNull() },
                    onProceedToPayment = { shippingName, shippingFee ->
                        backStack.add(
                            PaymentSimulationRoute(
                                productId = product.id,
                                rentalDays = route.rentalDays,
                                dateRangeLabel = route.dateRangeLabel,
                                returnDeadlineLabel = route.returnDeadlineLabel,
                                shippingName = shippingName,
                                shippingFee = shippingFee,
                            ),
                        )
                    },
                )
            }

            entry<PaymentSimulationRoute> { route ->
                val product = appState.findProduct(route.productId)
                PaymentSimulationScreen(
                    product = product,
                    rentalDays = route.rentalDays,
                    shippingName = route.shippingName,
                    shippingFee = route.shippingFee,
                    invoiceId = route.invoiceId,
                    onBack = { backStack.removeLastOrNull() },
                    onViewOrderDetail = {
                        backStack.add(
                            OrderDetailRoute(
                                invoiceId = route.invoiceId,
                                productId = product.id,
                                dateRangeLabel = route.dateRangeLabel,
                                returnDeadlineLabel = route.returnDeadlineLabel,
                            ),
                        )
                    },
                )
            }

            entry<OrderDetailRoute> { route ->
                val product = appState.findProduct(route.productId)
                val isTopLevelOrdersTab = backStack.size == 2 && backStack.firstOrNull() == HomeRoute
                OrderDetailScreen(
                    invoiceId = route.invoiceId,
                    product = product,
                    dateRangeLabel = route.dateRangeLabel,
                    showBottomNav = isTopLevelOrdersTab,
                    onBack = {
                        if (backStack.size > 1) backStack.removeLastOrNull()
                    },
                    onReturnClick = {
                        backStack.add(
                            ReturnClaimRoute(
                                invoiceId = route.invoiceId,
                                productId = product.id,
                            ),
                        )
                    },
                    onTabSelected = ::navigateTopTab,
                )
            }

            entry<ReturnClaimRoute> { route ->
                val product = appState.findProduct(route.productId)
                ReturnClaimScreen(
                    invoiceId = route.invoiceId,
                    product = product,
                    onBack = { backStack.removeLastOrNull() },
                )
            }

            entry<ChatRoute> {
                ChatInboxScreen(
                    onTabSelected = ::navigateTopTab,
                )
            }

            entry<ProfileRoute> {
                ProfileSwitchRoleScreen(
                    activeRole = appState.activeRole,
                    onRoleChange = appState::updateRole,
                    onOpenStoreDashboard = {
                        appState.updateRole(UserRole.LENDER)
                        backStack.add(StoreDashboardRoute)
                    },
                    onOpenDisputeCenter = {
                        backStack.add(ReturnClaimRoute())
                    },
                    onLogout = {
                        backStack.clearAndNavigateTo(LoginRoute)
                    },
                    onTabSelected = ::navigateTopTab,
                )
            }

            entry<StoreDashboardRoute> {
                StoreDashboardScreen(
                    storeProducts = appState.storeProducts,
                    onBack = { backStack.removeLastOrNull() },
                    onAddProduct = {
                        backStack.add(ManageProductRoute(productId = null))
                    },
                    onManageProduct = { productId ->
                        backStack.add(ManageProductRoute(productId = productId))
                    },
                )
            }

            entry<ManageProductRoute> { route ->
                ManageProductScreen(
                    existingProduct = appState.findProductOrNull(route.productId),
                    onBack = { backStack.removeLastOrNull() },
                    onSave = { updatedProduct ->
                        appState.saveProduct(updatedProduct)
                        backStack.removeLastOrNull()
                    },
                )
            }
        },
    )
}

private fun NavBackStack<NavKey>.navigateTopTab(tab: FlooBottomTab) {
    val target = when (tab) {
        FlooBottomTab.HOME -> HomeRoute
        FlooBottomTab.ORDERS -> OrderDetailRoute()
        FlooBottomTab.CHAT -> ChatRoute
        FlooBottomTab.PROFILE -> ProfileRoute
    }
    if (lastOrNull() == target) return
    clear()
    add(HomeRoute)
    if (target != HomeRoute) {
        add(target)
    }
}

private fun NavBackStack<NavKey>.clearAndNavigateTo(route: NavKey) {
    clear()
    add(route)
}
