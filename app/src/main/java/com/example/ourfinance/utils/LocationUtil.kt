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

            // Ambil yang ringkas saja
            address.subLocality ?:      // Nama kelurahan/kecamatan
            address.locality ?:         // Kota / kabupaten
            address.adminArea ?:        // Provinsi
            address.countryName ?:      // Negara
            "Lokasi tidak diketahui"
        } else {
            "Lokasi tidak diketahui"
        }
    } catch (e: Exception) {
        "Lokasi tidak diketahui"
    }
}
