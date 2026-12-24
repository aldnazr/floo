package com.anydev.floo.feature.home.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.anydev.floo.core.state.UiState
import com.anydev.floo.feature.home.data.model.ProductResponse
import com.anydev.floo.feature.home.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ProductViewModel @Inject constructor(private val repository: ProductRepository) :
    ViewModel() {
    private val _uiState = MutableStateFlow<UiState<ProductResponse>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        getProductList()
    }

    fun getProductList() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            repository.listProduct()
                .onSuccess {
                    _uiState.value = UiState.Success(it)
                }.onFailure {
                    _uiState.value = UiState.Error(it.message ?: "Terjadi Kesalahan")
                }
        }
    }
}