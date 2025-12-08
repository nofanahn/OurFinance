package com.example.ourfinance.data

import androidx.room.*

@Dao
interface TransaksiDao {

    @Insert
    suspend fun insert(transaksi: Transaksi)

    @Query("SELECT * FROM transaksi ORDER BY tanggal DESC")
    suspend fun getAll(): List<Transaksi>
}
