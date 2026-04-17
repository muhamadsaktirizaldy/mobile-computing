package com.example.androiddasar.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androiddasar.network.ApiClient
import com.example.androiddasar.ui.state.UserUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {
    //_uiState (private) bisa diubah nilai di dalam view model
    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)

    //uiState (public) hanya bisa dibaca oleh UI (read-only)
    val uiState: StateFlow<UserUiState> = _uiState

    init {
        fetchUsers()//panggil fungsi saat viewmodel pertama dibuat
    }

    fun fetchUsers(){
        viewModelScope.launch {
            try {
                //memanggil API (berjalan di background)
                val users = ApiClient.api.getUsers()

                //kirim data berhasil ke UI
                _uiState.value = UserUiState.Success(users)
            }catch (e: Exception){
                //kirim pesan error ke UI
                _uiState.value = UserUiState.Error("GAGAL MENGAMBIL DATA : ${e.message}")
            }
        }
    }
}