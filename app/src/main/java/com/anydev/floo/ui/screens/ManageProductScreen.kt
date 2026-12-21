package com.anydev.floo.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.anydev.floo.data.RentalProduct
import com.anydev.floo.data.FlooImageUrls
import com.anydev.floo.data.formatRupiah
import com.anydev.floo.data.parseRupiahDigits
import com.anydev.floo.ui.components.FlooAsyncImage
import com.anydev.floo.ui.components.FlooCard
import com.anydev.floo.ui.components.FlooContextualHeader
import com.anydev.floo.ui.components.FlooPrimaryButton
import com.anydev.floo.ui.components.FlooResponsiveContainer
import com.anydev.floo.ui.components.FlooStickyFooter
import com.anydev.floo.core.icons.add_a_photo

@Composable
fun ManageProductScreen(
    existingProduct: RentalProduct?,
    onBack: () -> Unit,
    onSave: (RentalProduct) -> Unit,
) {
    var name by remember(existingProduct?.id) {
        mutableStateOf(existingProduct?.title ?: "Kamera Mirrorless Sony A7")
    }
    var priceText by remember(existingProduct?.id) {
        mutableStateOf(formatRupiah(existingProduct?.dailyPrice ?: 250_000))
    }
    var depositText by remember(existingProduct?.id) {
        mutableStateOf(formatRupiah(existingProduct?.deposit ?: 350_000))
    }
    var specialTerms by remember(existingProduct?.id) {
        mutableStateOf(
            existingProduct?.specialTerms
                ?: "Wajib foto unboxing saat diterima dan kembalikan baterai dalam kondisi terisi.",
        )
    }
    var blockedDays by remember(existingProduct?.id) {
        mutableStateOf(existingProduct?.bookedDays ?: setOf(25, 26))
    }
    var pickedPhotoUri by remember { mutableStateOf<Uri?>(null) }

    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) {
            pickedPhotoUri = uri
        }
    }

    FlooResponsiveContainer {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .imePadding(),
            containerColor = MaterialTheme.colorScheme.surface,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                Box(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
                    FlooContextualHeader(
                        title = if (existingProduct == null) "Tambah Produk Sewa" else "Kelola Produk Sewa",
                        onBack = onBack,
                    )
                }
            },
            bottomBar = {
                FlooStickyFooter {
                    FlooPrimaryButton(
                        text = "Simpan Perubahan Produk",
                        onClick = {
                            val parsedPrice = parseRupiahDigits(priceText, existingProduct?.dailyPrice ?: 250_000)
                            val parsedDeposit = parseRupiahDigits(depositText, existingProduct?.deposit ?: 350_000)
                            val saved = if (existingProduct != null) {
                                existingProduct.copy(
                                    title = name.ifBlank { existingProduct.title },
                                    dailyPrice = parsedPrice,
                                    deposit = parsedDeposit,
                                    specialTerms = specialTerms,
                                    bookedDays = blockedDays,
                                )
                            } else {
                                RentalProduct(
                                    id = "produk-${System.currentTimeMillis()}",
                                    title = name.ifBlank { "Barang Sewa Baru" },
                                    description = "Barang sewa baru ditambahkan melalui dashboard toko.",
                                    categoryId = "kamera-drone",
                                    dailyPrice = parsedPrice,
                                    deposit = parsedDeposit,
                                    rating = 5.0,
                                    reviewCount = 0,
                                    distanceKm = 0.5,
                                    ownerName = "Lensa Kita Surabaya",
                                    ownerLocation = "Surabaya Barat",
                                    ownerReplyTime = "Balas ± 10 menit",
                                    ownerRating = 4.9,
                                    ownerAvatarUrl = FlooImageUrls.AVATAR_LENSA_KITA,
                                    imageUrls = listOf(FlooImageUrls.CAMERA_SONY_A7),
                                    bookedDays = blockedDays,
                                    defaultSelectedDays = setOf(20, 21),
                                    specialTerms = specialTerms,
                                )
                            }
                            onSave(saved)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "save_product_button",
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
                // Photo & Basic Info Card
                FlooCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(80.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .border(
                                        1.dp,
                                        MaterialTheme.colorScheme.outlineVariant,
                                        RoundedCornerShape(12.dp),
                                    ),
                            ) {
                                if (pickedPhotoUri != null) {
                                    AsyncImage(
                                        model = pickedPhotoUri,
                                        contentDescription = "Foto utama produk",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize(),
                                    )
                                } else {
                                    FlooAsyncImage(
                                        url = existingProduct?.imageUrls?.firstOrNull()
                                            ?: FlooImageUrls.CAMERA_SONY_A7,
                                        contentDescription = "Foto utama produk",
                                        modifier = Modifier.fillMaxSize(),
                                    )
                                }
                            }
                            Surface(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        picker.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                                        )
                                    }
                                    .testTag("add_product_photo_button"),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Icon(
                                        imageVector = add_a_photo,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Text(
                                        text = "Tambah Foto",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                }
                            }
                        }

                        ManageInputField(
                            label = "Nama Barang",
                            value = name,
                            onValueChange = { name = it },
                            testTag = "product_name_input",
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            ManageInputField(
                                label = "Harga / Hari",
                                value = priceText,
                                onValueChange = { priceText = it },
                                modifier = Modifier.weight(1f),
                                testTag = "product_price_input",
                            )
                            ManageInputField(
                                label = "Nominal Deposit",
                                value = depositText,
                                onValueChange = { depositText = it },
                                modifier = Modifier.weight(1f),
                                testTag = "product_deposit_input",
                            )
                        }

                        ManageInputField(
                            label = "Syarat Sewa Khusus",
                            value = specialTerms,
                            onValueChange = { specialTerms = it },
                            singleLine = false,
                            minLines = 2,
                            testTag = "product_terms_input",
                        )
                    }
                }

                // Block-out Dates Calendar
                FlooCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Blokir Tanggal (Block-out)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "Tandai tanggal saat barang dirawat atau dicuci.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Text(
                                text = "Mei 2026",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }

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

                        listOf((17..23).toList(), (24..30).toList()).forEach { week ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                week.forEach { day ->
                                    val isBlocked = day in blockedDays
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .minimumInteractiveComponentSize()
                                            .height(40.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(
                                                if (isBlocked) MaterialTheme.colorScheme.errorContainer
                                                else MaterialTheme.colorScheme.surfaceContainerLow,
                                            )
                                            .clickable {
                                                blockedDays = if (isBlocked) {
                                                    blockedDays - day
                                                } else {
                                                    blockedDays + day
                                                }
                                            }
                                            .testTag("block_day_$day"),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = day.toString(),
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                textDecoration = if (isBlocked) {
                                                    TextDecoration.LineThrough
                                                } else null,
                                            ),
                                            color = if (isBlocked) {
                                                MaterialTheme.colorScheme.onErrorContainer
                                            } else {
                                                MaterialTheme.colorScheme.onSurface
                                            },
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ManageInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    minLines: Int = 1,
    testTag: String,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = singleLine,
            minLines = minLines,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedContainerColor = MaterialTheme.colorScheme.surface,
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag(testTag),
        )
    }
}
