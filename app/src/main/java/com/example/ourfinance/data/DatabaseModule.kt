package com.example.ourfinance.data

import android.content.Context
import androidx.room.Room

object DatabaseModule {

    private var db: AppDatabase? = null

    fun provideDatabase(context: Context): AppDatabase {
        if (db == null) {
            db = Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "transaksi_db"
            ).fallbackToDestructiveMigration()
                .build()
        }
        return db!!
    }
}
