package com.example.ourfinance.data

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ourfinance.ui.TransaksiUiState
import kotlinx.coroutines.launch

class TransaksiViewModel(
    private val repo: TransaksiRepository
) : ViewModel() {

    var uiState = mutableStateOf(TransaksiUiState())
        private set

    fun onNominalChange(value: String) {
        uiState.value = uiState.value.copy(nominal = value)
    }

    fun onDeskripsiChange(value: String) {
        uiState.value = uiState.value.copy(deskripsi = value)
    }

    fun onTipeChange(value: String) {
        uiState.value = uiState.value.copy(tipe = value)
    }

    fun loadTransaksi() {
        viewModelScope.launch {
            val list = repo.getSemua()
            uiState.value = uiState.value.copy(listTransaksi = list)
        }
    }

    fun setLocation(lat: Double?, lon: Double?) {
        uiState.value = uiState.value.copy(
            latitude = lat,
            longitude = lon
        )
    }

    fun clearMessage() {
        uiState.value = uiState.value.copy(
            success = false,
            error = null
        )
    }

    fun submit() {
        val state = uiState.value

        if (state.nominal.isEmpty()) {
            uiState.value = state.copy(error = "Nominal harus diisi")
            return
        }

        viewModelScope.launch {
            uiState.value = state.copy(isLoading = true)

            repo.tambahTransaksi(
                Transaksi(
                    nominal = state.nominal.toInt(),
                    tipe = state.tipe,
                    deskripsi = state.deskripsi,
                    latitude = state.latitude,
                    longitude = state.longitude
                )
            )

            uiState.value = TransaksiUiState(success = true)
        }
    }
}