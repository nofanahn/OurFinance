package com.example.ourfinance.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ourfinance.data.TransaksiViewModel
import kotlinx.coroutines.delay

@Composable
fun FormTransaksiScreen(
    viewModel: TransaksiViewModel,
    onRequestLocation: () -> Unit
) {
    val state = viewModel.uiState.value

    Column(
        modifier = Modifier
            .padding(16.dp)
    ) {

        // NOMINAL
        OutlinedTextField(
            value = state.nominal,
            onValueChange = { viewModel.onNominalChange(it) },
            label = { Text("Nominal") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        // TIPE
        Row {
            RadioButton(
                selected = state.tipe == "pemasukan",
                onClick = { viewModel.onTipeChange("pemasukan") }
            )
            Text("Pemasukan")
            Spacer(Modifier.width(16.dp))
            RadioButton(
                selected = state.tipe == "pengeluaran",
                onClick = { viewModel.onTipeChange("pengeluaran") }
            )
            Text("Pengeluaran")
        }

        Spacer(Modifier.height(16.dp))

        // DESKRIPSI
        OutlinedTextField(
            value = state.deskripsi,
            onValueChange = { viewModel.onDeskripsiChange(it) },
            label = { Text("Deskripsi") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { onRequestLocation() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Update Lokasi")
        }

        Spacer(Modifier.height(24.dp))

        if (state.latitude != null && state.longitude != null) {
            Text("Lokasi Saat ini: ${state.latitude}, ${state.longitude}")
        }

        Spacer(Modifier.height(24.dp))

        // SUBMIT BUTTON
        Button(
            onClick = { viewModel.submit() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan Transaksi")
        }

        if (state.success) {
            LaunchedEffect(state.success) {
                delay(2000)
                viewModel.clearMessage()
            }

            Text(
                text = "Berhasil disimpan!",
                color = Color.Green,
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        if (state.error != null) {
            Text(state.error, color = Color.Red)
        }
    }
}
