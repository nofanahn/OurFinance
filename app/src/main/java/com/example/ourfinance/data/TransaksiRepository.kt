package com.example.ourfinance.data

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class TransaksiRepository(
    private val dao: TransaksiDao,
    private val firestore: FirebaseFirestore
) {

    suspend fun tambahTransaksi(transaksi: Transaksi) {
        // 1. Simpan ke Room
        dao.insert(transaksi)

        // 2. Simpan ke Firestore
        firestore.collection("transaksi")
            .add(transaksi.toMap())
            .await()
    }

    suspend fun getSemua() = dao.getAll()
}

// Helper mapping
fun Transaksi.toMap(): Map<String, Any?> = mapOf(
    "namaInput" to namaInput,
    "nominal" to nominal,
    "tipe" to tipe,
    "deskripsi" to deskripsi,
    "tanggal" to tanggal,
    "latitude" to latitude,
    "longitude" to longitude
)
