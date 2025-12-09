package com.example.ourfinance.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transaksi")
data class Transaksi(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val namaInput: String? = null,
    val nominal: Int,
    val tipe: String, // "pemasukan" atau "pengeluaran"
    val deskripsi: String,
    val tanggal: Long = System.currentTimeMillis(),
    val latitude: Double? = null,
    val longitude: Double? = null
)
