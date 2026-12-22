package com.anydev.floo.ui.screens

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.anydev.floo.core.icons.gavel
import com.anydev.floo.core.icons.lock
import com.anydev.floo.core.icons.photo_camera
import com.anydev.floo.core.icons.schedule
import com.anydev.floo.core.icons.shield
import com.anydev.floo.core.icons.verified_user
import com.anydev.floo.ui.components.FlooCard
import com.anydev.floo.ui.components.FlooContextualHeader
import com.anydev.floo.ui.components.FlooResponsiveContainer
import com.anydev.floo.ui.theme.FlooMonoSmall
import com.anydev.floo.core.icons.manage_accounts

private data class PolicyClause(
    val icon: ImageVector,
    val title: String,
    val body: String,
    val isWarningTint: Boolean = false,
)

@Composable
fun TermsPrivacyScreen(
    onBack: () -> Unit,
) {
    var showPrivacy by remember { mutableStateOf(false) }

    val termsClauses = remember {
        listOf(
            PolicyClause(
                icon = lock,
                title = "1. Deposit & Rekening Bersama",
                body = "Uang deposit ditahan sementara oleh Floo selama masa sewa berlangsung dan dicairkan kembali 100% ke peminjam setelah pemilik toko mengonfirmasi barang kembali dalam kondisi baik.",
            ),
            PolicyClause(
                icon = photo_camera,
                title = "2. Bukti Foto Unboxing & Pengembalian",
                body = "Peminjam wajib mengunggah foto kondisi barang saat diterima (unboxing) dan sebelum dikirim balik. Foto ini menjadi bukti utama jika ada klaim kerusakan atau sengketa.",
            ),
            PolicyClause(
                icon = schedule,
                title = "3. Keterlambatan & Denda",
                body = "Pengembalian melewati batas waktu dikenakan denda sesuai tarif per jam yang tertera pada halaman produk (contoh: Rp 15.000/jam) dan dipotong otomatis dari nilai deposit.",
                isWarningTint = true,
            ),
            PolicyClause(
                icon = gavel,
                title = "4. Pembatalan & Penyelesaian Sengketa",
                body = "Pembatalan minimal H-1 sebelum tanggal sewa mendapatkan pengembalian dana penuh. Jika terjadi perselisihan kondisi barang, tim Floo memediasi berdasarkan bukti foto sebelum dan sesudah sewa.",
            ),
        )
    }

    val privacyClauses = remember {
        listOf(
            PolicyClause(
                icon = verified_user,
                title = "1. Pendaftaran Tanpa e-KYC",
                body = "Floo tidak meminta foto KTP, swafoto biometrik, atau dokumen identitas kependudukan. Kami hanya menyimpan nama, email, nomor WhatsApp, dan alamat pengiriman.",
            ),
            PolicyClause(
                icon = shield,
                title = "2. Penggunaan Data Transaksi",
                body = "Alamat pengiriman dan nomor WhatsApp hanya digunakan untuk koordinasi kurir dan pencairan deposit, serta tidak dijual atau dibagikan ke pihak lain di luar transaksi aktif.",
            ),
            PolicyClause(
                icon = manage_accounts,
                title = "3. Kendali & Penghapusan Akun",
                body = "Anda dapat memperbarui data akun atau menghapus akun secara permanen kapan saja melalui halaman Pengaturan setelah seluruh transaksi aktif selesai.",
            ),
        )
    }

    FlooResponsiveContainer {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            containerColor = MaterialTheme.colorScheme.surface,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                Box(
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.surface)
                        .windowInsetsPadding(WindowInsets.statusBars),
                ) {
                    FlooContextualHeader(
                        title = "Ketentuan Sewa & Privasi",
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
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Meta row + Segmented Tab Switcher
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        Text(
                            text = "Berlaku untuk Semua Transaksi",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        )
                    }
                    Text(
                        text = "18 Mei 2026",
                        style = FlooMonoSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        DocumentTabButton(
                            label = "Ketentuan Sewa",
                            selected = !showPrivacy,
                            onClick = { showPrivacy = false },
                            modifier = Modifier.weight(1f),
                        )
                        DocumentTabButton(
                            label = "Kebijakan Privasi",
                            selected = showPrivacy,
                            onClick = { showPrivacy = true },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }

                val activeClauses = if (showPrivacy) privacyClauses else termsClauses
                activeClauses.forEach { clause ->
                    FlooCard {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = clause.icon,
                                    contentDescription = null,
                                    tint = if (clause.isWarningTint) {
                                        MaterialTheme.colorScheme.secondary
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    },
                                    modifier = Modifier.size(20.dp),
                                )
                                Text(
                                    text = clause.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                            Text(
                                text = clause.body,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DocumentTabButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    
) {
    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
            )
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) {
                MaterialTheme.colorScheme.onPrimary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            textAlign = TextAlign.Center,
            maxLines = 1,
        )
    }
}
