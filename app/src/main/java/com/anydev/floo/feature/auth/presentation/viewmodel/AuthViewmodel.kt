package com.anydev.floo.feature.auth.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.anydev.floo.core.state.UiState
import com.anydev.floo.feature.auth.data.model.LoginRequest
import com.anydev.floo.feature.auth.data.model.LoginResponse
import com.anydev.floo.feature.auth.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AuthViewmodel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<LoginResponse>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    fun login(loginRequest: LoginRequest) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.login(loginRequest)
                .onSuccess { _uiState.value = UiState.Success(it) }
                .onFailure {
                    _uiState.value = UiState.Error(it.message ?: "Terjadi Kesalahan")
                }
        }
    }
}