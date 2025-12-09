package com.example.ourfinance.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.ourfinance.data.TransaksiViewModel
import com.example.ourfinance.utils.formatTimestamp
import com.example.ourfinance.utils.getLocationName

@Composable
fun ListTransaksiScreen(viewModel: TransaksiViewModel) {

    // Load data saat layar dibuka
    LaunchedEffect(Unit) {
        viewModel.loadTransaksi()
    }

    val state = viewModel.uiState.value
    val data = state.listTransaksi
    val context = LocalContext.current

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Transaksi")

        LazyColumn {
            items(data) { item ->

                // Konversi lat/long → nama lokasi
                val lokasiNama = remember(item.latitude, item.longitude) {
                    if (item.latitude != null && item.longitude != null) {
                        getLocationName(context, item.latitude, item.longitude)
                    } else {
                        "Lokasi tidak tersedia"
                    }
                }

                Card(
                    modifier = Modifier
                        .padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Diinput oleh: ${item.namaInput ?: "-"}")
                        Text("Nominal: ${item.nominal}")
                        Text("Tipe: ${item.tipe}")
                        Text("Deskripsi: ${item.deskripsi}")
                        Text("Tanggal: ${formatTimestamp(item.tanggal)}")

                        // Tampilan lokasi
                        Text("Lokasi: $lokasiNama")
                    }
                }
            }
        }
    }
}
