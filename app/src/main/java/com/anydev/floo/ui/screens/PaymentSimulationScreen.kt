package com.anydev.floo.ui.screens 

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.anydev.floo.core.icons.account_balance
import com.anydev.floo.core.icons.account_balance_wallet
import com.anydev.floo.core.icons.cancel
import com.anydev.floo.core.icons.check_circle
import com.anydev.floo.core.icons.error
import com.anydev.floo.core.icons.science
import com.anydev.floo.data.FlooMockData
import com.anydev.floo.data.RentalProduct
import com.anydev.floo.data.formatRupiah
import com.anydev.floo.ui.components.FlooCard
import com.anydev.floo.ui.components.FlooContextualHeader
import com.anydev.floo.ui.components.FlooOutlinedButton
import com.anydev.floo.ui.components.FlooPrimaryButton
import com.anydev.floo.ui.components.FlooResponsiveContainer
import com.anydev.floo.ui.theme.EmeraldTeal
import com.anydev.floo.ui.theme.FlooMonoSmall
import com.anydev.floo.ui.theme.WarmAmber

private enum class PaymentSimResult {
    NONE,
    SUCCESS,
    FAILED,
}

@Composable
fun PaymentSimulationScreen(
    product: RentalProduct,
    rentalDays: Int,
    shippingName: String,
    shippingFee: Int,
    invoiceId: String,
    onBack: () -> Unit,
    onViewOrderDetail: () -> Unit,
) {
    var selectedMethod by remember { mutableStateOf(FlooMockData.paymentMethods.first()) }
    var simResult by remember { mutableStateOf(PaymentSimResult.NONE) }

    val rentalSubtotal = product.dailyPrice * rentalDays
    val totalPay = rentalSubtotal + product.deposit + shippingFee

    FlooResponsiveContainer {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            containerColor = MaterialTheme.colorScheme.surface,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                Box(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
                    FlooContextualHeader(
                        title = "Simulasi Pembayaran",
                        onBack = onBack,
                    )
                }
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                // Warm Amber Simulation Banner
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    border = BorderStroke(1.dp, WarmAmber),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = science,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = "Mode Simulasi: Tidak ada uang asli yang ditarik.",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                        )
                    }
                }

                // Invoice Summary Card
                FlooCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Nomor Invoice",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = invoiceId,
                                style = FlooMonoSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Total Tagihan (Sewa + Deposit + Ongkir)",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = formatRupiah(totalPay),
                                style = MaterialTheme.typography.displayMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            InvoiceLineRow("Sewa ${product.title} ($rentalDays hari)", formatRupiah(rentalSubtotal))
                            InvoiceLineRow("Deposit Jaminan (Kembali)", formatRupiah(product.deposit))
                            InvoiceLineRow(shippingName.substringBefore(" ("), formatRupiah(shippingFee))
                        }
                    }
                }

                // Payment Method Selection
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Metode Pembayaran (Simulasi)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    FlooMockData.paymentMethods.forEach { method ->
                        val isSelected = method.id == selectedMethod.id
                        val icon = if (method.id == "va") {
                            account_balance
                        } else {
                            account_balance_wallet
                        }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { selectedMethod = method }
                                .testTag("payment_method_${method.id}"),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outlineVariant
                                },
                            ),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 10.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { selectedMethod = method },
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = MaterialTheme.colorScheme.primary,
                                    ),
                                )
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    tint = if (method.id == "va") {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        EmeraldTeal
                                    },
                                    modifier = Modifier.size(24.dp),
                                )
                                Column {
                                    Text(
                                        text = method.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = method.subtitle,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                }

                // Simulation Feedback Banner
                if (simResult != PaymentSimResult.NONE) {
                    val isSuccess = simResult == PaymentSimResult.SUCCESS
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSuccess) {
                            MaterialTheme.colorScheme.surfaceVariant
                        } else {
                            MaterialTheme.colorScheme.errorContainer
                        },
                        border = BorderStroke(
                            1.dp,
                            if (isSuccess) EmeraldTeal else MaterialTheme.colorScheme.error,
                        ),
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = if (isSuccess) {
                                        check_circle
                                    } else {
                                        error
                                    },
                                    contentDescription = null,
                                    tint = if (isSuccess) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onErrorContainer
                                    },
                                    modifier = Modifier.size(20.dp),
                                )
                                Text(
                                    text = if (isSuccess) {
                                        "Pembayaran simulasi berhasil! Pesanan diteruskan ke pemilik barang."
                                    } else {
                                        "Pembayaran simulasi gagal. Silakan coba metode pembayaran lain."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (isSuccess) {
                                        MaterialTheme.colorScheme.onSurface
                                    } else {
                                        MaterialTheme.colorScheme.onErrorContainer
                                    },
                                )
                            }
                            if (isSuccess) {
                                FlooPrimaryButton(
                                    text = "Lihat Detail Pesanan",
                                    onClick = onViewOrderDetail,
                                    modifier = Modifier.fillMaxWidth(),
                                    testTag = "open_order_detail_button",
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Simulation Action Buttons
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    FlooPrimaryButton(
                        text = "Simulasikan Bayar Berhasil",
                        leadingIcon = check_circle,
                        onClick = { simResult = PaymentSimResult.SUCCESS },
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "simulate_success_button",
                    )
                    FlooOutlinedButton(
                        text = "Simulasikan Bayar Gagal",
                        leadingIcon = cancel,
                        accentColor = MaterialTheme.colorScheme.error,
                        onClick = { simResult = PaymentSimResult.FAILED },
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "simulate_fail_button",
                    )
                }
            }
        }
    }
}

@Composable
private fun InvoiceLineRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
