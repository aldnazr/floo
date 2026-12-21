package com.anydev.floo.ui.screens 

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.anydev.floo.core.icons.chevron_right
import com.anydev.floo.core.icons.gavel
import com.anydev.floo.core.icons.location_on
import com.anydev.floo.core.icons.logout
import com.anydev.floo.core.icons.settings
import com.anydev.floo.core.icons.storefront
import com.anydev.floo.core.icons.swap_horiz
import com.anydev.floo.data.FlooImageUrls
import com.anydev.floo.data.UserRole
import com.anydev.floo.ui.components.FlooAsyncImage
import com.anydev.floo.ui.components.FlooBadge
import com.anydev.floo.ui.components.FlooBottomNavBar
import com.anydev.floo.ui.components.FlooBottomTab
import com.anydev.floo.ui.components.FlooCard
import com.anydev.floo.ui.components.FlooCircleIconButton
import com.anydev.floo.ui.components.FlooResponsiveContainer
import com.anydev.floo.ui.theme.EmeraldTeal

@Composable
fun ProfileSwitchRoleScreen(
    activeRole: UserRole,
    onRoleChange: (UserRole) -> Unit,
    onOpenStoreDashboard: () -> Unit,
    onOpenDisputeCenter: () -> Unit,
    onLogout: () -> Unit,
    onTabSelected: (FlooBottomTab) -> Unit,
) {
    var infoDialogTitle by remember { mutableStateOf<String?>(null) }
    var infoDialogMessage by remember { mutableStateOf<String?>(null) }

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
                            text = "Profil Saya",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        FlooCircleIconButton(
                            icon = settings,
                            contentDescription = "Pengaturan akun",
                            onClick = {
                                infoDialogTitle = "Pengaturan Akun"
                                infoDialogMessage = "Preferensi notifikasi, privasi, dan mode simulasi Floo siap digunakan."
                            },
                            testTag = "profile_settings_button",
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }
            },
            bottomBar = {
                FlooBottomNavBar(
                    activeTab = FlooBottomTab.PROFILE,
                    onTabSelected = onTabSelected,
                )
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
                // Identity Block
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
                                url = FlooImageUrls.AVATAR_LENSA_KITA,
                                contentDescription = "Foto profil Nadia Pratama",
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape),
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "Nadia Pratama",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "0812-3456-7890 • Surabaya Barat",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        TextButton(
                            onClick = {
                                infoDialogTitle = "Ubah Profil"
                                infoDialogMessage = "Data profil Nadia Pratama (Surabaya Barat) aktif pada mode simulasi UI."
                            },
                        ) {
                            Text(
                                text = "Ubah",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                }

                // Switch Role Card
                FlooCard(borderColor = EmeraldTeal) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp),
                            ) {
                                Text(
                                    text = "Mode Peran Aplikasi",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = if (activeRole == UserRole.RENTER) {
                                        "Aktif sebagai Peminjam (Renter)"
                                    } else {
                                        "Aktif sebagai Penyewa / Pemilik Toko (Lender)"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Icon(
                                imageVector = swap_horiz,
                                contentDescription = null,
                                tint = EmeraldTeal,
                                modifier = Modifier.size(24.dp),
                            )
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            SegmentedTabButton(
                                label = "Mode Peminjam",
                                selected = activeRole == UserRole.RENTER,
                                onClick = { onRoleChange(UserRole.RENTER) },
                                modifier = Modifier.weight(1f),
                                testTag = "role_renter_button",
                            )
                            SegmentedTabButton(
                                label = "Mode Penyewa",
                                selected = activeRole == UserRole.LENDER,
                                onClick = { onRoleChange(UserRole.LENDER) },
                                modifier = Modifier.weight(1f),
                                testTag = "role_lender_button",
                            )
                        }
                    }
                }

                // Mock Wallet & Deposit Balance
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
                                text = "Dompet Simulasi",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            FlooBadge(text = "Mode Simulasi")
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            WalletStatBox(
                                label = "Saldo Tersedia",
                                amount = "Rp 1.250.000",
                                amountColor = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.weight(1f),
                            )
                            WalletStatBox(
                                label = "Deposit Ditahan",
                                amount = "Rp 200.000",
                                amountColor = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }

                // Account Menu List
                FlooCard {
                    Column {
                        ProfileMenuRow(
                            icon = location_on,
                            label = "Alamat Pengiriman",
                            onClick = {
                                infoDialogTitle = "Alamat Pengiriman Utama"
                                infoDialogMessage = "Jl. Mayjen Sungkono No. 45, Surabaya Barat, Jawa Timur 60225"
                            },
                            testTag = "menu_addresses",
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        ProfileMenuRow(
                            icon = storefront,
                            label = "Buka Dashboard Toko",
                            onClick = onOpenStoreDashboard,
                            testTag = "menu_store_dashboard",
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        ProfileMenuRow(
                            icon = gavel,
                            label = "Pusat Resolusi Sengketa",
                            onClick = onOpenDisputeCenter,
                            testTag = "menu_dispute_center",
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(onClick = onLogout)
                                .padding(horizontal = 16.dp, vertical = 16.dp)
                                .testTag("logout_button"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Icon(
                                imageVector = logout,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(20.dp),
                            )
                            Text(
                                text = "Keluar Akun",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.error,
                            )
                        }
                    }
                }
            }
        }
    }

    if (infoDialogTitle != null && infoDialogMessage != null) {
        AlertDialog(
            onDismissRequest = {
                infoDialogTitle = null
                infoDialogMessage = null
            },
            title = { Text(infoDialogTitle.orEmpty()) },
            text = { Text(infoDialogMessage.orEmpty()) },
            confirmButton = {
                TextButton(
                    onClick = {
                        infoDialogTitle = null
                        infoDialogMessage = null
                    },
                ) {
                    Text("Tutup")
                }
            },
        )
    }
}

@Composable
private fun WalletStatBox(
    label: String,
    amount: String,
    amountColor: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = amount,
            style = MaterialTheme.typography.titleMedium,
            color = amountColor,
        )
    }
}

@Composable
private fun ProfileMenuRow(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    testTag: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .testTag(testTag),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        Icon(
            imageVector = chevron_right,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp),
        )
    }
}
