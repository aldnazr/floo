package com.anydev.floo.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.anydev.floo.core.icons.receipt_long
import com.anydev.floo.core.icons.schedule
import com.anydev.floo.core.data.OrderRecord
import com.anydev.floo.core.data.OrderStatus
import com.anydev.floo.core.data.RentalProduct
import com.anydev.floo.core.data.formatRupiah
import com.anydev.floo.ui.components.FlooAsyncImage
import com.anydev.floo.ui.components.FlooBottomNavBar
import com.anydev.floo.ui.components.FlooBottomTab
import com.anydev.floo.ui.components.FlooCard
import com.anydev.floo.ui.components.FlooCircleIconButton
import com.anydev.floo.ui.components.FlooResponsiveContainer
import com.anydev.floo.ui.theme.FlooMonoSmall
import com.anydev.floo.core.icons.history
import com.anydev.floo.core.icons.payments
import com.anydev.floo.core.icons.verified

@Composable
fun OrdersListScreen(
    orders: List<OrderRecord>,
    products: List<RentalProduct>,
    onOpenOrderDetail: (OrderRecord) -> Unit,
    onOpenPayment: (OrderRecord) -> Unit,
    onRentAgain: (String) -> Unit,
    onTabSelected: (FlooBottomTab) -> Unit,
) {
    var selectedFilter by remember { mutableStateOf<OrderStatus?>(null) }
    var showHistoryDialog by remember { mutableStateOf(false) }

    val filteredOrders = remember(orders, selectedFilter) {
        if (selectedFilter == null) orders else orders.filter { it.status == selectedFilter }
    }

    FlooResponsiveContainer {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.surface,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface)
                        .windowInsetsPadding(WindowInsets.statusBars),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Pesanan Saya",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        FlooCircleIconButton(
                            icon = history,
                            contentDescription = "Riwayat transaksi",
                            onClick = { showHistoryDialog = true },
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }
            },
            bottomBar = {
                FlooBottomNavBar(
                    activeTab = FlooBottomTab.ORDERS,
                    onTabSelected = onTabSelected,
                )
            },
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        OrderFilterChip(
                            label = "Semua (${orders.size})",
                            selected = selectedFilter == null,
                            onClick = { selectedFilter = null },
                        )
                        OrderStatus.entries.forEach { status ->
                            OrderFilterChip(
                                label = status.filterLabel,
                                selected = selectedFilter == status,
                                onClick = { selectedFilter = status },

                            )
                        }
                    }
                }

                if (filteredOrders.isEmpty()) {
                    item {
                        FlooCard {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = receipt_long,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(36.dp),
                                )
                                Text(
                                    text = "Belum ada pesanan pada status ini",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "Coba pilih filter lain atau mulai sewa barang dari Beranda.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                } else {
                    items(filteredOrders, key = { it.invoiceId }) { order ->
                        val product =
                            products.firstOrNull { it.id == order.productId } ?: products.first()
                        OrderListCard(
                            order = order,
                            product = product,
                            onPrimaryAction = {
                                when (order.status) {
                                    OrderStatus.ACTIVE -> onOpenOrderDetail(order)
                                    OrderStatus.PENDING -> onOpenPayment(order)
                                    OrderStatus.DONE -> onRentAgain(order.productId)
                                }
                            },
                        )
                    }
                }
            }
        }
    }

    if (showHistoryDialog) {
        val completedCount = orders.count { it.status == OrderStatus.DONE }
        val activeCount = orders.count { it.status == OrderStatus.ACTIVE }
        val pendingCount = orders.count { it.status == OrderStatus.PENDING }
        AlertDialog(
            onDismissRequest = { showHistoryDialog = false },
            title = { Text("Ringkasan Transaksi") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Total pesanan tercatat: ${orders.size} transaksi.")
                    Text("• Sedang disewa: $activeCount")
                    Text("• Menunggu pembayaran: $pendingCount")
                    Text("• Selesai & deposit cair: $completedCount")
                }
            },
            confirmButton = {
                TextButton(onClick = { showHistoryDialog = false }) {
                    Text("Tutup")
                }
            },
        )
    }
}

@Composable
private fun OrderFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = if (selected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.surfaceContainerLowest
        },
        border = if (selected) {
            null
        } else {
            BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        },
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) {
                MaterialTheme.colorScheme.onPrimary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            maxLines = 1,
        )
    }
}

@Composable
private fun OrderListCard(
    order: OrderRecord,
    product: RentalProduct,
    onPrimaryAction: () -> Unit,
) {
    val badgeBg: Color
    val badgeContent: Color
    val badgeIcon: ImageVector
    when (order.status) {
        OrderStatus.ACTIVE -> {
            badgeBg = MaterialTheme.colorScheme.secondaryContainer
            badgeContent = MaterialTheme.colorScheme.onSecondaryContainer
            badgeIcon = schedule
        }

        OrderStatus.PENDING -> {
            badgeBg = MaterialTheme.colorScheme.surfaceVariant
            badgeContent = MaterialTheme.colorScheme.onSurface
            badgeIcon = payments
        }

        OrderStatus.DONE -> {
            badgeBg = MaterialTheme.colorScheme.surfaceContainerLow
            badgeContent = MaterialTheme.colorScheme.primary
            badgeIcon = verified
        }
    }

    FlooCard(
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = order.invoiceId,
                    style = FlooMonoSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Box(
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(badgeBg)
                        .padding(horizontal = 8.dp, vertical = 3.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = badgeIcon,
                            contentDescription = null,
                            tint = badgeContent,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = order.statusBadgeText,
                            style = MaterialTheme.typography.labelSmall,
                            color = badgeContent,
                            maxLines = 1,
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FlooAsyncImage(
                    url = product.imageUrls.firstOrNull().orEmpty(),
                    contentDescription = product.title,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(
                            1.dp,
                            MaterialTheme.colorScheme.outlineVariant,
                            RoundedCornerShape(12.dp)
                        ),
                )
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = product.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = product.ownerName,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = order.metaSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = order.totalLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = formatRupiah(order.totalAmount),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }

                if (order.status == OrderStatus.ACTIVE) {
                    Button(
                        onClick = onPrimaryAction,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    ) {
                        Text(
                            text = order.actionLabel,
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1,
                        )
                    }
                } else {
                    OutlinedButton(
                        onClick = onPrimaryAction,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            contentColor = MaterialTheme.colorScheme.onSurface,
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    ) {
                        Text(
                            text = order.actionLabel,
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}
