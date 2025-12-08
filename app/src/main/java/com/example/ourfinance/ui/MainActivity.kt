package com.example.ourfinance.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.ourfinance.data.DatabaseModule
import com.example.ourfinance.data.TransaksiRepository
import com.example.ourfinance.data.TransaksiViewModel
import com.example.ourfinance.navigation.AppNavGraph
import com.example.ourfinance.ui.theme.OurFinanceTheme
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = DatabaseModule.provideDatabase(this)
        val firestore = FirebaseFirestore.getInstance()
        val repo = TransaksiRepository(db.transaksiDao(), firestore)
        val viewModel = TransaksiViewModel(repo)

        setContent {
            val navController = rememberNavController()
            AppNavGraph(navController, viewModel)
        }
    }
}
