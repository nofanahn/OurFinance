package com.example.ourfinance.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ourfinance.data.Transaksi
import com.example.ourfinance.data.TransaksiViewModel
import com.example.ourfinance.utils.formatTimestamp

@Composable
fun ListTransaksiScreen(viewModel: TransaksiViewModel) {

    LaunchedEffect(Unit) {
        viewModel.loadTransaksi()
    }

    val state = viewModel.uiState.value
    val data = state.listTransaksi

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Transaksi")

        LazyColumn {
            items(data) { item ->
                Column(modifier = Modifier.padding(8.dp)) {
                    Text("Nominal: ${item.nominal}")
                    Text("Tipe: ${item.tipe}")
                    Text("Deskripsi: ${item.deskripsi}")
                    Text(text = formatTimestamp(item.tanggal))
                }
            }
        }
    }
}
