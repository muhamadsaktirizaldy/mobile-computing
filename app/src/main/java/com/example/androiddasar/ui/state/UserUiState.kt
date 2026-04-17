package com.example.androiddasar.ui.state

import com.example.androiddasar.model.User

//sealed clas membatasi tipe turunan hanya yang terdaftar disini
sealed class UserUiState {
    object Loading : UserUiState()
    data class Success(val users: List<User>) : UserUiState()
    data class Error (val message: String) : UserUiState()
}