package com.anydev.floo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.anydev.floo.core.data.FlooMockData
import com.anydev.floo.core.data.FlooPreferencesStore
import com.anydev.floo.core.data.FlooUserPreferences
import com.anydev.floo.core.data.UserRole
import com.anydev.floo.state.FlooAppState
import com.anydev.floo.state.rememberFlooAppState
import com.anydev.floo.ui.components.FlooBottomTab
import com.anydev.floo.ui.screens.ChatInboxScreen
import com.anydev.floo.ui.screens.CheckoutScreen
import com.anydev.floo.feature.home.presentation.screen.HomeDiscoveryScreen
import com.anydev.floo.ui.screens.LoginScreen
import com.anydev.floo.ui.screens.ManageProductScreen
import com.anydev.floo.ui.screens.OrderDetailScreen
import com.anydev.floo.ui.screens.PaymentSimulationScreen
import com.anydev.floo.ui.screens.ProductDetailScreen
import com.anydev.floo.ui.screens.ProfileSwitchRoleScreen
import com.anydev.floo.ui.screens.RegisterScreen
import com.anydev.floo.ui.screens.ReturnClaimScreen
import com.anydev.floo.ui.screens.SettingsScreen
import com.anydev.floo.ui.screens.StoreDashboardScreen
import com.anydev.floo.ui.screens.ChangePasswordScreen
import com.anydev.floo.ui.screens.OrdersListScreen
import com.anydev.floo.ui.screens.PayoutAccountScreen
import com.anydev.floo.ui.screens.TermsPrivacyScreen
import com.anydev.floo.ui.screens.WhatsAppNumberScreen
import kotlinx.coroutines.launch

@Composable
fun FlooNavHost(
    appState: FlooAppState = rememberFlooAppState(),
) {
    val backStack = rememberNavBackStack(HomeRoute)

    var products by remember { mutableStateOf(FlooMockData.initialProducts) }
    val context = LocalContext.current
    val preferencesStore = remember(context.applicationContext) {
        FlooPreferencesStore(context.applicationContext)
    }
    val preferences by preferencesStore.preferencesFlow.collectAsStateWithLifecycle(
        initialValue = FlooUserPreferences(),
    )

    val scope = rememberCoroutineScope()

    fun navigateTopTab(tab: FlooBottomTab) {
        backStack.navigateTopTab(tab)
    }

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
//        transitionSpec = {
//            ContentTransform(
//                targetContentEnter = fadeIn(tween(220)) + slideInHorizontally(tween(220)) { it / 8 },
//                initialContentExit = fadeOut(tween(150)),
//            )
//        },
//        popTransitionSpec = {
//            fadeIn(tween(180)) togetherWith (fadeOut(tween(150)) + slideOutHorizontally(tween(180)) { it / 8 })
//        },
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

            entry<OrdersRoute> {
                OrdersListScreen(
                    orders = FlooMockData.initialOrders,
                    products = products,
                    onOpenOrderDetail = { order ->
                        backStack.add(
                            OrderDetailRoute(
                                invoiceId = order.invoiceId,
                                productId = order.productId,
                                dateRangeLabel = order.dateRangeLabel,
                                returnDeadlineLabel = order.returnDeadlineLabel,
                            ),
                        )
                    },
                    onOpenPayment = { order ->
                        backStack.add(
                            PaymentSimulationRoute(
                                productId = order.productId,
                                rentalDays = order.rentalDays,
                                dateRangeLabel = order.dateRangeLabel,
                                returnDeadlineLabel = order.returnDeadlineLabel,
                                shippingName = order.shippingName,
                                shippingFee = order.shippingFee,
                                invoiceId = order.invoiceId,
                            ),
                        )
                    },
                    onRentAgain = { productId ->
                        backStack.add(ProductDetailRoute(productId = productId))
                    },
                    onTabSelected = ::navigateTopTab,
                )
            }

            entry<OrderDetailRoute> { route ->
                val product = appState.findProduct(route.productId)
                val isTopLevelOrdersTab =
                    backStack.size == 2 && backStack.firstOrNull() == HomeRoute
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
                    onOpenSettings = { backStack.add(SettingsRoute) },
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

            entry<SettingsRoute> {
                SettingsScreen(
                    preferences = preferences,
                    onBack = { backStack.removeLastOrNull() },
                    onOpenChangePassword = { backStack.add(ChangePasswordRoute) },
                    onOpenWhatsApp = { backStack.add(WhatsAppNumberRoute) },
                    onOpenPayoutAccount = { backStack.add(PayoutAccountRoute) },
                    onOpenTermsPrivacy = { backStack.add(TermsPrivacyRoute) },
                    onToggleRentalDeadline = { enabled ->
                        scope.launch { preferencesStore.setNotifyRentalDeadline(enabled) }
                    },
                    onToggleOrderStatus = { enabled ->
                        scope.launch { preferencesStore.setNotifyOrderStatus(enabled) }
                    },
                    onToggleChatMessages = { enabled ->
                        scope.launch { preferencesStore.setNotifyChatMessages(enabled) }
                    },
                    onTogglePromos = { enabled ->
                        scope.launch { preferencesStore.setNotifyPromos(enabled) }
                    },
                    onSelectDefaultLocation = { location ->
                        scope.launch { preferencesStore.updateDefaultLocation(location) }
                    },
                    onSelectLanguage = { language ->
                        scope.launch { preferencesStore.updateAppLanguage(language) }
                    },
                    onConfirmDeleteAccount = {
                        scope.launch {
                            preferencesStore.clearAll()
                            backStack.clear()
                            backStack.add(LoginRoute)
                        }
                    },
                )
            }

            entry<ChangePasswordRoute> {
                ChangePasswordScreen(
                    onBack = { backStack.removeLastOrNull() },
                    onPasswordUpdated = { label ->
                        scope.launch { preferencesStore.updatePasswordLastUpdated(label) }
                    },
                )
            }

            entry<WhatsAppNumberRoute> {
                WhatsAppNumberScreen(
                    currentNumber = preferences.whatsappNumber,
                    onBack = { backStack.removeLastOrNull() },
                    onSaveNumber = { number ->
                        scope.launch { preferencesStore.updateWhatsAppNumber(number) }
                    },
                )
            }

            entry<PayoutAccountRoute> {
                PayoutAccountScreen(
                    preferences = preferences,
                    onBack = { backStack.removeLastOrNull() },
                    onSaveAccount = { bankName, accountNumber, accountHolder ->
                        scope.launch {
                            preferencesStore.updatePayoutAccount(
                                bankName = bankName,
                                accountNumber = accountNumber,
                                accountHolder = accountHolder,
                            )
                        }
                    },
                )
            }

            entry<TermsPrivacyRoute> {
                TermsPrivacyScreen(
                    onBack = { backStack.removeLastOrNull() },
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
        FlooBottomTab.ORDERS -> OrdersRoute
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
