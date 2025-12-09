package com.example.ourfinance.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class TransaksiViewModelFactory(
    private val repo: TransaksiRepository,
    private val pref: AuthPreferences
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TransaksiViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TransaksiViewModel(repo, pref) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}