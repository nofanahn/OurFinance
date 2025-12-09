package com.example.ourfinance.utils

import android.content.Context
import android.location.Geocoder
import java.util.Locale

fun getLocationName(context: Context, lat: Double, lon: Double): String {
    return try {
        val geocoder = Geocoder(context, Locale.getDefault())
        val result = geocoder.getFromLocation(lat, lon, 1)

        if (!result.isNullOrEmpty()) {
            val address = result[0]

            address.getAddressLine(0) ?: "Lokasi tidak diketahui"
        } else {
            "Lokasi tidak diketahui"
        }
    } catch (e: Exception) {
        "Lokasi tidak diketahui"
    }
}
