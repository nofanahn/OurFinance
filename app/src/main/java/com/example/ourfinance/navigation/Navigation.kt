package com.example.ourfinance.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ourfinance.data.TransaksiViewModel
import com.example.ourfinance.ui.DashboardScreen
import com.example.ourfinance.ui.FormTransaksiScreen
import com.example.ourfinance.ui.ListTransaksiScreen

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object FormTransaksi : Screen("form_transaksi")
    object ListTransaksi : Screen("list_transaksi")
}

@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: TransaksiViewModel,
    onRequestLocation: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onToForm = { navController.navigate(Screen.FormTransaksi.route) },
                onToList = { navController.navigate(Screen.ListTransaksi.route) }
            )
        }

        composable(Screen.FormTransaksi.route) {
            FormTransaksiScreen(
                viewModel = viewModel,
                onRequestLocation = onRequestLocation
            )
        }

        composable(Screen.ListTransaksi.route) {
            ListTransaksiScreen(viewModel)
        }
    }
}
