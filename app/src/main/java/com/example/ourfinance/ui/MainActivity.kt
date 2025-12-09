package com.example.ourfinance.ui

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.navigation.compose.rememberNavController
import com.example.ourfinance.data.AuthPreferences
import com.example.ourfinance.data.AuthViewModel
import com.example.ourfinance.data.DatabaseModule
import com.example.ourfinance.data.TransaksiRepository
import com.example.ourfinance.data.TransaksiViewModel
import com.example.ourfinance.navigation.AppNavGraph
import com.google.android.gms.location.LocationServices
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {

    private val locationPermission = Manifest.permission.ACCESS_FINE_LOCATION

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = DatabaseModule.provideDatabase(this)
        val firestore = FirebaseFirestore.getInstance()
        val repo = TransaksiRepository(db.transaksiDao(), firestore)
        val pref = AuthPreferences(this)
        val viewModel = TransaksiViewModel(repo, pref)
        val authVm = AuthViewModel(pref)

        // Launcher minta izin lokasi
        val launcher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) getLocation(viewModel, authVm)

        }

        setContent {
            val navController = rememberNavController()

            AppNavGraph(
                navController = navController,
                viewModel = viewModel,
                authViewModel = authVm,
                onRequestLocation = {
                    launcher.launch(locationPermission)
                }
            )
        }
    }

    private fun getLocation(
        transaksiVm: TransaksiViewModel,
        authVm: AuthViewModel
    ) {
        val provider = LocationServices.getFusedLocationProviderClient(this)

        provider.lastLocation.addOnSuccessListener { loc ->
            if (loc != null) {
                // lokasi untuk transaksi
                transaksiVm.setLocation(loc.latitude, loc.longitude)

                // lokasi untuk login radius check
                authVm.setLocation(loc.latitude, loc.longitude)
            } else {
                // lokasi null → kirim error ke UI
                authVm.setError("Lokasi tidak terbaca. Coba ulangi.")
            }
        }
    }

}
