package com.example.ourfinance.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ourfinance.data.TransaksiViewModel

@Composable
fun DashboardScreen(
    onToForm: () -> Unit,
    onToList: () -> Unit,
) {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Dashboard", modifier = Modifier.padding(bottom = 24.dp))
        Button(
            onClick = onToForm,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah Transaksi")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onToList,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Lihat Daftar Transaksi")
        }
    }
}
