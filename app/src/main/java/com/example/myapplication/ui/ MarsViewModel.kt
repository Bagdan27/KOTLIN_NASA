package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.MarsPhoto
import com.example.myapplication.network.MarsApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class MarsUiState {
    object Loading : MarsUiState()
    data class Success(val photos: List<MarsPhoto>) : MarsUiState()
    data class Error(val message: String) : MarsUiState()
}

class MarsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<MarsUiState>(MarsUiState.Loading)
    val uiState: StateFlow<MarsUiState> = _uiState

    init {
        getMarsPhotos()
    }

    fun getMarsPhotos() {
        viewModelScope.launch {
            _uiState.value = MarsUiState.Loading
            try {
                val response = MarsApi.retrofitService.getPhotos()
                _uiState.value = MarsUiState.Success(response.photos.take(20))
            } catch (e: Exception) {
                _uiState.value = MarsUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}