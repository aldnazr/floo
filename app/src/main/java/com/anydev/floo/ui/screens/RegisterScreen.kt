package com.anydev.floo.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.anydev.floo.ui.components.FlooCard
import com.anydev.floo.ui.components.FlooContextualHeader
import com.anydev.floo.ui.components.FlooPrimaryButton
import com.anydev.floo.ui.components.FlooResponsiveContainer
import com.anydev.floo.ui.theme.EmeraldTeal
import com.anydev.floo.core.icons.bolt

@Composable
fun RegisterScreen(
    onBack: () -> Unit,
    onRegisterSuccess: () -> Unit,
) {
    val nameState = rememberTextFieldState()
    val emailState = rememberTextFieldState()
    val whatsappState = rememberTextFieldState()
    val addressState = rememberTextFieldState()
    val passwordState = rememberTextFieldState()

    FlooResponsiveContainer {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
                .windowInsetsPadding(WindowInsets.statusBars)
                .navigationBarsPadding()
                .imePadding(),
        ) {
            FlooContextualHeader(
                title = "Daftar Cepat",
                onBack = onBack,
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = bolt,
                            contentDescription = null,
                            tint = EmeraldTeal,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = "Tanpa proses e-KYC. Isi profil dasar dan langsung masuk ke Beranda Floo.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                // Form Card
                FlooCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        RegisterTextField(
                            state = nameState,
                            label = "Nama Lengkap",
                            placeholder = "Contoh: Nadia Pratama",
                            testTag = "register_name_input",
                        )
                        RegisterTextField(
                            state = emailState,
                            label = "Email",
                            placeholder = "nama@email.com",
                            keyboardType = KeyboardType.Email,
                            testTag = "register_email_input",
                        )
                        RegisterTextField(
                            state = whatsappState,
                            label = "Nomor WhatsApp",
                            placeholder = "0812-3456-7890",
                            keyboardType = KeyboardType.Phone,
                            testTag = "register_wa_input",
                        )
                        RegisterTextField(
                            state = addressState,
                            label = "Alamat Pengiriman Utama",
                            placeholder = "Jl. Mayjen Sungkono No. 45, Surabaya Barat",
                            singleLine = false,
                            minLines = 2,
                            testTag = "register_address_input",
                        )
                        RegisterTextField(
                            state = passwordState,
                            label = "Kata Sandi",
                            placeholder = "Minimal 8 karakter",
                            isPassword = true,
                            testTag = "register_password_input",
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        FlooPrimaryButton(
                            text = "Daftar & Mulai Sewa",
                            onClick = onRegisterSuccess,
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "register_submit_button",
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Sudah punya akun? ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = "Masuk",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onBack)
                            .padding(horizontal = 4.dp, vertical = 8.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun RegisterTextField(
    modifier: Modifier = Modifier,
    state: TextFieldState,
    label: String,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1,
    isPassword: Boolean = false,
    testTag: String = "",
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        val shape = RoundedCornerShape(12.dp)
        val colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
        )
        val fieldModifier = modifier
            .fillMaxWidth()
            .testTag(testTag)

        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        if (isPassword) {
            OutlinedSecureTextField(
                state = state,
                placeholder = { Text(placeholder) },
                textObfuscationMode = TextObfuscationMode.RevealLastTyped,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                shape = shape,
                colors = colors,
                modifier = fieldModifier,
            )
        } else {
            OutlinedTextField(
                state = state,
                placeholder = { Text(placeholder) },
                lineLimits = if (singleLine) {
                    TextFieldLineLimits.SingleLine
                } else {
                    TextFieldLineLimits.MultiLine(minHeightInLines = minLines)
                },
                keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                shape = shape,
                colors = colors,
                modifier = fieldModifier,
            )
        }
    }
}