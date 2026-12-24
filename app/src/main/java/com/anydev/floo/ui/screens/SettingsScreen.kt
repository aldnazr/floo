package com.anydev.floo.ui.screens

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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.anydev.floo.core.icons.account_balance
import com.anydev.floo.core.icons.chevron_right
import com.anydev.floo.core.icons.location_on
import com.anydev.floo.core.icons.lock
import com.anydev.floo.core.data.FlooMockData
import com.anydev.floo.core.data.FlooUserPreferences
import com.anydev.floo.ui.components.FlooCard
import com.anydev.floo.ui.components.FlooContextualHeader
import com.anydev.floo.ui.components.FlooResponsiveContainer
import com.anydev.floo.core.icons.call
import com.anydev.floo.core.icons.delete_forever
import com.anydev.floo.core.icons.description
import com.anydev.floo.core.icons.translate

@Composable
fun SettingsScreen(
    preferences: FlooUserPreferences,
    onBack: () -> Unit,
    onOpenChangePassword: () -> Unit,
    onOpenWhatsApp: () -> Unit,
    onOpenPayoutAccount: () -> Unit,
    onOpenTermsPrivacy: () -> Unit,
    onToggleRentalDeadline: (Boolean) -> Unit,
    onToggleOrderStatus: (Boolean) -> Unit,
    onToggleChatMessages: (Boolean) -> Unit,
    onTogglePromos: (Boolean) -> Unit,
    onSelectDefaultLocation: (String) -> Unit,
    onSelectLanguage: (String) -> Unit,
    onConfirmDeleteAccount: () -> Unit,
) {
    var showLocationDialog by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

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
                        title = "Pengaturan",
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
                verticalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                // Section 1: Akun & Keamanan
                SettingsSection(title = "Akun & Keamanan") {
                    FlooCard {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            SettingsNavRow(
                                icon = lock,
                                title = "Ubah Kata Sandi",
                                subtitle = preferences.passwordLastUpdatedLabel,
                                onClick = onOpenChangePassword,
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            SettingsNavRow(
                                icon = call,
                                title = "Nomor WhatsApp",
                                subtitle = preferences.whatsappNumber,
                                onClick = onOpenWhatsApp,
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            SettingsNavRow(
                                icon = account_balance,
                                title = "Rekening Pencairan Deposit",
                                subtitle = preferences.maskedAccountSummary,
                                onClick = onOpenPayoutAccount,
                            )
                        }
                    }
                }

                // Section 2: Notifikasi
                SettingsSection(title = "Notifikasi") {
                    FlooCard {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            SettingsSwitchRow(
                                title = "Pengingat Batas Waktu Sewa",
                                subtitle = "Notifikasi 3 jam sebelum tenggat pengembalian",
                                checked = preferences.notifyRentalDeadline,
                                onCheckedChange = onToggleRentalDeadline,
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            SettingsSwitchRow(
                                title = "Status Pesanan & Kurir",
                                subtitle = "Pembaruan pengiriman dan pencairan deposit",
                                checked = preferences.notifyOrderStatus,
                                onCheckedChange = onToggleOrderStatus,
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            SettingsSwitchRow(
                                title = "Pesan Chat Masuk",
                                subtitle = "Balasan cepat dari pemilik toko atau penyewa",
                                checked = preferences.notifyChatMessages,
                                onCheckedChange = onToggleChatMessages,
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            SettingsSwitchRow(
                                title = "Promo & Rekomendasi",
                                subtitle = "Info barang populer di sekitar ${preferences.defaultLocation}",
                                checked = preferences.notifyPromos,
                                onCheckedChange = onTogglePromos,
                            )
                        }
                    }
                }

                // Section 3: Preferensi & Bantuan
                SettingsSection(title = "Preferensi & Bantuan") {
                    FlooCard {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            SettingsValueRow(
                                icon = location_on,
                                title = "Lokasi Default",
                                value = preferences.defaultLocation,
                                onClick = { showLocationDialog = true },
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            SettingsValueRow(
                                icon = translate,
                                title = "Bahasa Aplikasi",
                                value = preferences.appLanguage,
                                onClick = { showLanguageDialog = true },
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            SettingsValueRow(
                                icon = description,
                                title = "Ketentuan Sewa & Privasi",
                                value = null,
                                onClick = onOpenTermsPrivacy,
                            )
                        }
                    }
                }

                // Section 4: Destructive Action
                FlooCard {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDeleteDialog = true }
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = delete_forever,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = "Hapus Akun Permanen",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                }
            }
        }
    }

    if (showLocationDialog) {
        OptionPickerDialog(
            title = "Pilih Lokasi Default",
            options = FlooMockData.locations,
            selected = preferences.defaultLocation,
            onDismiss = { showLocationDialog = false },
            onSelect = { location ->
                onSelectDefaultLocation(location)
                showLocationDialog = false
            },
        )
    }

    if (showLanguageDialog) {
        OptionPickerDialog(
            title = "Pilih Bahasa Aplikasi",
            options = FlooMockData.appLanguages,
            selected = preferences.appLanguage,
            onDismiss = { showLanguageDialog = false },
            onSelect = { language ->
                onSelectLanguage(language)
                showLanguageDialog = false
            },
        )
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Hapus Akun Permanen?") },
            text = {
                Text(
                    "Seluruh preferensi lokal yang tersimpan di perangkat ini akan direset dan Anda akan keluar ke halaman masuk.",
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        onConfirmDeleteAccount()
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error,
                    ),
                ) {
                    Text("Hapus Akun")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Batal")
                }
            },
        )
    }
}

@Composable
private fun SettingsSection(
    title: String,
    content: @Composable () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 4.dp),
        )
        content()
    }
}

@Composable
private fun SettingsNavRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Icon(
            imageVector = chevron_right,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp),
        )
    }
}

@Composable
private fun SettingsSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedTrackColor = MaterialTheme.colorScheme.primary,
                checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
            ),
            modifier = Modifier,
        )
    }
}

@Composable
private fun SettingsValueRow(
    icon: ImageVector,
    title: String,
    value: String?,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.weight(1f),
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
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            if (value != null) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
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
}

@Composable
private fun OptionPickerDialog(
    title: String,
    options: List<String>,
    selected: String,
    onDismiss: () -> Unit,
    onSelect: (String) -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column {
                options.forEach { option ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelect(option) }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        RadioButton(
                            selected = option == selected,
                            onClick = { onSelect(option) },
                        )
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Tutup")
            }
        },
    )
}
