package com.example.ourfinance.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ourfinance.data.AuthViewModel

@Composable
fun LoginScreen(
    vm: AuthViewModel,
    onRequestLocation: () -> Unit,
    onSuccess: (String) -> Unit
) {
    val state by vm.state.collectAsState()

    Column(modifier = Modifier.padding(20.dp)) {

        OutlinedTextField(
            value = state.name,
            onValueChange = vm::onNameChange,
            label = { Text("Nama") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text("Role:")
        Row {
            RadioButton(
                selected = state.role == "admin",
                onClick = { vm.onRoleChange("admin") }
            )
            Text("Admin")

            Spacer(Modifier.width(16.dp))

            RadioButton(
                selected = state.role == "warga",
                onClick = { vm.onRoleChange("warga") }
            )
            Text("Warga")
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { onRequestLocation() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ambil Lokasi")
        }

        if (state.latitude != null) {
            Text("Koordinat: ${state.latitude}, ${state.longitude}")
            vm.checkRadius()
        }

        if (state.error != null) {
            Text(state.error!!, color = MaterialTheme.colorScheme.error)
        }

        if (state.successMessage != null) {
            Text(
                state.successMessage!!, color = Color(0xFF2E7D32)
            )
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                vm.login {
                    onSuccess(state.role)
                }
            },
            enabled = state.inRadius,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Log In")
        }
    }
}
