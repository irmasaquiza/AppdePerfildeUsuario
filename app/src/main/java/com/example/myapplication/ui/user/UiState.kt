package com.example.myapplication.ui.user

import com.example.myapplication.data.User

sealed class UiState { // crea estados para la pantalla
    data object Loading : UiState()
    data class Success(val user: User) : UiState()
    data class Error(val message: String) : UiState()
}