package com.anydev.floo.ui.screens 

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.anydev.floo.core.icons.photo_camera
import com.anydev.floo.data.RentalProduct
import com.anydev.floo.data.formatShortDeposit
import com.anydev.floo.ui.components.FlooBadge
import com.anydev.floo.ui.components.FlooCard
import com.anydev.floo.ui.components.FlooContextualHeader
import com.anydev.floo.ui.components.FlooOutlinedButton
import com.anydev.floo.ui.components.FlooPrimaryButton
import com.anydev.floo.ui.components.FlooResponsiveContainer
import com.anydev.floo.ui.theme.FlooMonoSmall
import com.anydev.floo.core.icons.check_circle
import com.anydev.floo.core.icons.report

@Composable
fun ReturnClaimScreen(
    invoiceId: String,
    product: RentalProduct,
    onBack: () -> Unit,
) {
    var showLenderPanel by remember { mutableStateOf(false) }
    var resiNumber by remember { mutableStateOf("") }
    var returnPhotoUri by remember { mutableStateOf<Uri?>(null) }
    var uploadedReturnPhoto by remember { mutableStateOf(false) }

    var checkPhysical by remember { mutableStateOf(true) }
    var checkAccessories by remember { mutableStateOf(true) }
    var checkOnTime by remember { mutableStateOf(true) }

    var dialogTitle by remember { mutableStateOf<String?>(null) }
    var dialogMessage by remember { mutableStateOf<String?>(null) }

    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) {
            returnPhotoUri = uri
            uploadedReturnPhoto = true
        }
    }

    FlooResponsiveContainer {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .imePadding(),
            containerColor = MaterialTheme.colorScheme.surface,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                Box(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
                    FlooContextualHeader(
                        title = "Pengembalian Barang",
                        subtitle = invoiceId,
                        isSubtitleMono = true,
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
                // Role Switcher
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    SegmentedTabButton(
                        label = "Kirim Balik (Peminjam)",
                        selected = !showLenderPanel,
                        onClick = { showLenderPanel = false },
                        modifier = Modifier.weight(1f),
                        testTag = "return_tab_renter",
                    )
                    SegmentedTabButton(
                        label = "Cek Kondisi (Pemilik)",
                        selected = showLenderPanel,
                        onClick = { showLenderPanel = true },
                        modifier = Modifier.weight(1f),
                        testTag = "return_tab_lender",
                    )
                }

                if (!showLenderPanel) {
                    // Panel 1: Renter Return Flow
                    FlooCard {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(
                                text = "1. Upload Foto Kondisi Akhir",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = "Ambil foto barang sebelum dikemas ulang agar pengembalian deposit berjalan lancar.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )

                            if (returnPhotoUri != null) {
                                AsyncImage(
                                    model = returnPhotoUri,
                                    contentDescription = "Foto kondisi akhir barang",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(140.dp)
                                        .clip(RoundedCornerShape(12.dp)),
                                )
                            } else if (uploadedReturnPhoto) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Icon(
                                            imageVector = check_circle,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                        )
                                        Text(
                                            text = "Foto kondisi akhir tersimpan (Mode Simulasi)",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                    }
                                }
                            }

                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        picker.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                                        )
                                    }
                                    .testTag("upload_return_photo_button"),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                            ) {
                                Row(
                                    modifier = Modifier.padding(vertical = 16.dp, horizontal = 12.dp),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = photo_camera,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Text(
                                        text = "  Upload Foto Sebelum Kirim Balik",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                }
                            }
                        }
                    }

                    FlooCard {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(
                                text = "2. Input Resi / Panggil Kurir",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "Nomor Resi Pengembalian",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                OutlinedTextField(
                                    value = resiNumber,
                                    onValueChange = { resiNumber = it },
                                    placeholder = { Text("Contoh: JNE-8829104421", style = FlooMonoSmall) },
                                    singleLine = true,
                                    textStyle = FlooMonoSmall.copy(color = MaterialTheme.colorScheme.onSurface),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("return_resi_input"),
                                )
                            }
                            FlooPrimaryButton(
                                text = "Konfirmasi Pengembalian Barang",
                                onClick = {
                                    dialogTitle = "Pengembalian Dikonfirmasi"
                                    val resiText = resiNumber.ifBlank { "Kurir Instan Dijemput" }
                                    dialogMessage = "Nomor resi \"$resiText\" dicatat untuk pesanan $invoiceId. Pemilik akan memeriksa kondisi barang sebelum deposit dicairkan."
                                },
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "confirm_return_button",
                            )
                        }
                    }
                } else {
                    // Panel 2: Lender Inspection & Dispute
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
                                    text = "Checklist Kondisi Kembali",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f),
                                )
                                FlooBadge(text = formatShortDeposit(product.deposit))
                            }

                            ChecklistRow(
                                label = "Fisik barang utuh & berfungsi normal",
                                checked = checkPhysical,
                                onCheckedChange = { checkPhysical = it },
                            )
                            ChecklistRow(
                                label = "Kelengkapan (baterai, charger, tas) lengkap",
                                checked = checkAccessories,
                                onCheckedChange = { checkAccessories = it },
                            )
                            ChecklistRow(
                                label = "Dikembalikan tepat waktu",
                                checked = checkOnTime,
                                onCheckedChange = { checkOnTime = it },
                            )

                            FlooPrimaryButton(
                                text = "Aman — Cairkan Deposit ke Peminjam",
                                leadingIcon = check_circle,
                                onClick = {
                                    dialogTitle = "Deposit Dicairkan (Simulasi)"
                                    dialogMessage = "Pesanan $invoiceId selesai. Deposit dikembalikan 100% ke saldo simulasi peminjam."
                                },
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "release_deposit_button",
                            )
                            FlooOutlinedButton(
                                text = "Bermasalah — Ajukan Klaim Deposit",
                                leadingIcon = report,
                                accentColor = MaterialTheme.colorScheme.error,
                                onClick = {
                                    dialogTitle = "Klaim Deposit Diajukan (Simulasi)"
                                    dialogMessage = "Laporan kondisi untuk pesanan $invoiceId diteruskan ke Pusat Resolusi Sengketa Floo untuk peninjauan foto unboxing & kondisi akhir."
                                },
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "claim_deposit_button",
                            )
                        }
                    }
                }
            }
        }
    }

    if (dialogTitle != null && dialogMessage != null) {
        AlertDialog(
            onDismissRequest = {
                dialogTitle = null
                dialogMessage = null
            },
            title = { Text(dialogTitle.orEmpty()) },
            text = { Text(dialogMessage.orEmpty()) },
            confirmButton = {
                TextButton(
                    onClick = {
                        dialogTitle = null
                        dialogMessage = null
                    },
                ) {
                    Text("Mengerti")
                }
            },
        )
    }
}

@Composable
fun SegmentedTabButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String? = null,
) {
    Surface(
        modifier = modifier
            .height(44.dp)
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier),
        shape = RoundedCornerShape(8.dp),
        color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 8.dp),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (selected) {
                    MaterialTheme.colorScheme.onPrimary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                maxLines = 1,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun ChecklistRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = MaterialTheme.colorScheme.primary,
            ),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}
