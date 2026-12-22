package com.anydev.floo.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.anydev.floo.core.icons.check_circle
import com.anydev.floo.core.icons.error
import com.anydev.floo.core.icons.shield
import com.anydev.floo.ui.components.FlooCard
import com.anydev.floo.ui.components.FlooContextualHeader
import com.anydev.floo.ui.components.FlooPasswordField
import com.anydev.floo.ui.components.FlooPrimaryButton
import com.anydev.floo.ui.components.FlooResponsiveContainer
import com.anydev.floo.ui.theme.EmeraldTeal
import kotlinx.coroutines.flow.drop

@Composable
fun ChangePasswordScreen(
    onBack: () -> Unit,
    onPasswordUpdated: (String) -> Unit,
) {
    val currentPasswordState = rememberTextFieldState(initialText = "rahasia123")
    val newPasswordState = rememberTextFieldState()
    val confirmPasswordState = rememberTextFieldState()

    var showCurrent by remember { mutableStateOf(false) }
    var showNew by remember { mutableStateOf(false) }
    var showConfirm by remember { mutableStateOf(false) }

    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showSavedBanner by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        snapshotFlow {
            Triple(
                currentPasswordState.text.toString(),
                newPasswordState.text.toString(),
                confirmPasswordState.text.toString(),
            )
        }.drop(1).collect {
            errorMessage = null
            showSavedBanner = false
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
                Box(
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.surface)
                        .windowInsetsPadding(WindowInsets.statusBars),
                ) {
                    FlooContextualHeader(
                        title = "Ubah Kata Sandi",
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
                // Security Note Banner
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = shield,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = "Gunakan kata sandi yang kuat dan berbeda dari akun lain untuk menjaga keamanan saldo depositmu.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                // Password Form Card
                FlooCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        FlooPasswordField(
                            state = currentPasswordState,
                            label = "Kata Sandi Saat Ini",
                            placeholder = "Masukkan kata sandi saat ini",
                            visible = showCurrent,
                            onToggleVisible = { showCurrent = !showCurrent },
                        )

                        FlooPasswordField(
                            state = newPasswordState,
                            label = "Kata Sandi Baru",
                            placeholder = "Masukkan kata sandi baru",
                            visible = showNew,
                            onToggleVisible = { showNew = !showNew },
                            helperText = "Minimal 8 karakter, kombinasi huruf dan angka.",
                        )

                        FlooPasswordField(
                            state = confirmPasswordState,
                            label = "Konfirmasi Kata Sandi Baru",
                            placeholder = "Ulangi kata sandi baru",
                            visible = showConfirm,
                            onToggleVisible = { showConfirm = !showConfirm },
                        )

                        if (errorMessage != null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.errorContainer,
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = error,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Text(
                                        text = errorMessage.orEmpty(),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onErrorContainer,
                                    )
                                }
                            }
                        }

                        if (showSavedBanner) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                border = BorderStroke(1.dp, EmeraldTeal),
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
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Text(
                                        text = "Kata sandi berhasil diperbarui.",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                }
                            }
                        }

                        FlooPrimaryButton(
                            text = "Simpan Kata Sandi Baru",
                            onClick = {
                                val currentPassword = currentPasswordState.text.toString()
                                val newPassword = newPasswordState.text.toString()
                                val confirmPassword = confirmPasswordState.text.toString()
                                val hasLetter = newPassword.any { it.isLetter() }
                                val hasDigit = newPassword.any { it.isDigit() }
                                when {
                                    currentPassword.isBlank() -> {
                                        errorMessage = "Masukkan kata sandi saat ini."
                                    }

                                    newPassword.length < 8 || !hasLetter || !hasDigit -> {
                                        errorMessage =
                                            "Kata sandi baru minimal 8 karakter dengan huruf dan angka."
                                    }

                                    newPassword != confirmPassword -> {
                                        errorMessage = "Konfirmasi kata sandi baru tidak cocok."
                                    }

                                    else -> {
                                        errorMessage = null
                                        showSavedBanner = true
                                        newPasswordState.clearText()
                                        confirmPasswordState.clearText()
                                        onPasswordUpdated("Terakhir diubah baru saja")
                                    }
                                }
                            },
                        )
                    }
                }
            }
        }
    }
}
