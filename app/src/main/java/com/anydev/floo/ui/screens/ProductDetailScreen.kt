package com.anydev.floo.ui.screens 

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.anydev.floo.core.icons.chevron_right
import com.anydev.floo.core.icons.share
import com.anydev.floo.core.icons.starFilled
import com.anydev.floo.core.icons.verified_user
import com.anydev.floo.ui.theme.EmeraldTeal
import com.anydev.floo.ui.theme.WarmAmber
import com.anydev.floo.data.RentalProduct
import com.anydev.floo.data.formatRupiah
import com.anydev.floo.ui.components.FlooAsyncImage
import com.anydev.floo.ui.components.FlooBadge
import com.anydev.floo.ui.components.FlooCard
import com.anydev.floo.ui.components.FlooCircleIconButton
import com.anydev.floo.ui.components.FlooContextualHeader
import com.anydev.floo.ui.components.FlooPrimaryButton
import com.anydev.floo.ui.components.FlooResponsiveContainer
import com.anydev.floo.ui.components.FlooStickyFooter
import kotlinx.coroutines.launch

@Composable
fun ProductDetailScreen(
    product: RentalProduct,
    onBack: () -> Unit,
    onRentNow: (rentalDays: Int, dateRangeLabel: String, returnDeadlineLabel: String) -> Unit,
) {
    val images = product.imageUrls.ifEmpty { listOf("") }
    val pagerState = rememberPagerState(pageCount = { images.size })
    val scope = rememberCoroutineScope()

    var selectedDays by remember(product.id) { mutableStateOf(product.defaultSelectedDays) }
    var showShareDialog by remember { mutableStateOf(false) }

    val sortedDays = selectedDays.sorted()
    val rentalDaysCount = maxOf(1, selectedDays.size)
    val subtotal = rentalDaysCount * product.dailyPrice
    val totalPay = subtotal + product.deposit

    val firstDay = sortedDays.firstOrNull() ?: 20
    val lastDay = sortedDays.lastOrNull() ?: 22
    val dateRangeLabel = if (firstDay == lastDay) {
        "$firstDay Mei 2026 ($rentalDaysCount hari)"
    } else {
        "$firstDay–$lastDay Mei 2026 ($rentalDaysCount hari)"
    }
    val returnDeadlineLabel = "$lastDay Mei, 17:00 WIB"

    FlooResponsiveContainer {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.surface,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                Box(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
                    FlooContextualHeader(
                        title = "Detail Produk",
                        onBack = onBack,
                        trailing = {
                            FlooCircleIconButton(
                                icon = share,
                                contentDescription = "Bagikan produk",
                                onClick = { showShareDialog = true },
                                testTag = "share_product_button",
                            )
                        },
                    )
                }
            },
            bottomBar = {
                FlooStickyFooter {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Total Bayar",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = formatRupiah(totalPay),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        FlooPrimaryButton(
                            text = "Sewa Sekarang",
                            onClick = { onRentNow(rentalDaysCount, dateRangeLabel, returnDeadlineLabel) },
                            testTag = "rent_now_button",
                        )
                    }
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
                // Image Carousel
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            HorizontalPager(
                                state = pagerState,
                                modifier = Modifier.fillMaxSize(),
                            ) { page ->
                                FlooAsyncImage(
                                    url = images[page],
                                    contentDescription = "${product.title} foto ${page + 1}",
                                    modifier = Modifier.fillMaxSize(),
                                    iconSize = 40.dp,
                                )
                            }

                            if (images.size > 1) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.CenterEnd)
                                        .padding(end = 8.dp)
                                        .minimumInteractiveComponentSize()
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.surfaceContainerLowest)
                                        .border(
                                            1.dp,
                                            MaterialTheme.colorScheme.outlineVariant,
                                            CircleShape,
                                        )
                                        .clickable {
                                            scope.launch {
                                                val next = (pagerState.currentPage + 1) % images.size
                                                pagerState.animateScrollToPage(next)
                                            }
                                        },
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = chevron_right,
                                        contentDescription = "Foto berikutnya",
                                        tint = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.size(20.dp),
                                    )
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(12.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.inverseSurface)
                                    .padding(horizontal = 10.dp, vertical = 3.dp),
                            ) {
                                Text(
                                    text = "${pagerState.currentPage + 1} / ${images.size}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.inverseOnSurface,
                                )
                            }
                        }
                    }

                    if (images.size > 1) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            repeat(images.size) { index ->
                                val active = pagerState.currentPage == index
                                Box(
                                    modifier = Modifier
                                        .padding(horizontal = 3.dp)
                                        .width(if (active) 20.dp else 8.dp)
                                        .height(6.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (active) MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.outlineVariant,
                                        ),
                                )
                            }
                        }
                    }
                }

                // Title & Price
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        FlooBadge(
                            text = "Deposit Kembali 100%",
                            leadingIcon = verified_user,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                        ) {
                            Icon(
                                imageVector = starFilled,
                                contentDescription = null,
                                tint = WarmAmber,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = "${product.rating} (${product.reviewCount} ulasan)",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }

                    Text(
                        text = product.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )

                    Text(
                        text = buildAnnotatedString {
                            withStyle(
                                SpanStyle(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontFamily = MaterialTheme.typography.titleLarge.fontFamily,
                                    fontWeight = MaterialTheme.typography.titleLarge.fontWeight,
                                    fontSize = MaterialTheme.typography.titleLarge.fontSize,
                                ),
                            ) {
                                append(formatRupiah(product.dailyPrice))
                            }
                            withStyle(
                                SpanStyle(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontFamily = MaterialTheme.typography.bodySmall.fontFamily,
                                    fontSize = MaterialTheme.typography.bodySmall.fontSize,
                                ),
                            ) {
                                append("/hari")
                            }
                        },
                    )
                }

                if (product.description.isNotBlank()) {
                    FlooCard {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = "Deskripsi Barang",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = product.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }

                // Owner Card
                FlooCard {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            FlooAsyncImage(
                                url = product.ownerAvatarUrl,
                                contentDescription = "Foto profil ${product.ownerName}",
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape),
                                iconSize = 22.dp,
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = product.ownerName,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "${product.ownerLocation} • ${product.ownerReplyTime}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                        ) {
                            Icon(
                                imageVector = starFilled,
                                contentDescription = null,
                                tint = WarmAmber,
                                modifier = Modifier.size(14.dp),
                            )
                            Text(
                                text = product.ownerRating.toString(),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }

                // Interactive Availability Calendar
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
                                text = "Pilih Tanggal Sewa",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = "Mei 2026",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }

                        // Legend
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            CalendarLegendItem(
                                label = "Tersedia",
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                borderColor = EmeraldTeal,
                            )
                            CalendarLegendItem(
                                label = "Dipilih",
                                color = MaterialTheme.colorScheme.primary,
                                borderColor = null,
                            )
                            CalendarLegendItem(
                                label = "Terpesan",
                                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                borderColor = null,
                            )
                        }

                        // Day headers
                        val dayNames = listOf("Min", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab")
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            dayNames.forEach { d ->
                                Text(
                                    text = d,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(vertical = 4.dp),
                                )
                            }
                        }

                        // Two weeks grid (May 17-30)
                        val weeks = listOf((17..23).toList(), (24..30).toList())
                        weeks.forEach { week ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                week.forEach { day ->
                                    val isBooked = day in product.bookedDays
                                    val isSelected = day in selectedDays
                                    val bgColor = when {
                                        isBooked -> MaterialTheme.colorScheme.surfaceContainerHigh
                                        isSelected -> MaterialTheme.colorScheme.primary
                                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                                    }
                                    val textColor = when {
                                        isBooked -> MaterialTheme.colorScheme.onSurfaceVariant
                                        isSelected -> MaterialTheme.colorScheme.onPrimary
                                        else -> MaterialTheme.colorScheme.onSurface
                                    }
                                    val borderStroke = if (!isBooked && !isSelected) {
                                        BorderStroke(1.dp, EmeraldTeal)
                                    } else null

                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .minimumInteractiveComponentSize()
                                            .height(40.dp)
                                            .alpha(if (isBooked) 0.6f else 1f)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(bgColor)
                                            .then(
                                                if (borderStroke != null) {
                                                    Modifier.border(borderStroke, RoundedCornerShape(8.dp))
                                                } else Modifier,
                                            )
                                            .clickable(enabled = !isBooked) {
                                                selectedDays = if (isSelected && selectedDays.size > 1) {
                                                    selectedDays - day
                                                } else {
                                                    selectedDays + day
                                                }
                                            }
                                            .testTag("calendar_day_$day"),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = day.toString(),
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                textDecoration = if (isBooked) TextDecoration.LineThrough else null,
                                            ),
                                            color = textColor,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Transparent Price Breakdown
                FlooCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "Rincian Harga Transparan",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = "Harga Sewa ($rentalDaysCount hari x ${formatRupiah(product.dailyPrice)})",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f),
                            )
                            Text(
                                text = formatRupiah(subtotal),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Uang Jaminan / Deposit",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                Text(
                                    text = "Otomatis dikembalikan setelah barang aman",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = formatRupiah(product.deposit),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    if (showShareDialog) {
        AlertDialog(
            onDismissRequest = { showShareDialog = false },
            title = { Text("Bagikan Produk") },
            text = { Text("Tautan sewa \"${product.title}\" siap dibagikan ke temanmu (mode simulasi).") },
            confirmButton = {
                TextButton(onClick = { showShareDialog = false }) {
                    Text("Tutup")
                }
            },
        )
    }
}

@Composable
private fun CalendarLegendItem(
    label: String,
    color: Color,
    borderColor: Color?,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(color)
                .then(
                    if (borderColor != null) {
                        Modifier.border(1.dp, borderColor, RoundedCornerShape(3.dp))
                    } else Modifier,
                ),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
