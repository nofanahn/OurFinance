package com.example.ourfinance.ui

import com.example.ourfinance.data.Transaksi

data class TransaksiUiState(
    val namaInput: String = "",
    val nominal: String = "",
    val tipe: String = "pemasukan",
    val deskripsi: String = "",
    val latitude: Double? = null,
    val longitude: Double? = null,
    val isLoading: Boolean = false,
    val success: Boolean = false,
    val error: String? = null,
    val listTransaksi: List<Transaksi> = emptyList(),

)
