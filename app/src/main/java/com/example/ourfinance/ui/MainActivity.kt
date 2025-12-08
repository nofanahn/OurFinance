package com.example.ourfinance.ui

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.navigation.compose.rememberNavController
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
        val viewModel = TransaksiViewModel(repo)

        // Launcher minta izin lokasi
        val launcher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) getLocation(viewModel)
        }

        setContent {
            val navController = rememberNavController()

            AppNavGraph(
                navController = navController,
                viewModel = viewModel,
                onRequestLocation = {
                    launcher.launch(locationPermission)
                }
            )
        }
    }

    // Fungsi ambil lokasi (harus di luar onCreate)
    private fun getLocation(viewModel: TransaksiViewModel) {
        val provider = LocationServices.getFusedLocationProviderClient(this)

        provider.lastLocation.addOnSuccessListener { loc ->
            if (loc != null) {
                viewModel.setLocation(loc.latitude, loc.longitude)
            }
        }
    }
}
