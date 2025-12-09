package com.example.ourfinance.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Transaksi::class], version = 5)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transaksiDao(): TransaksiDao
}
