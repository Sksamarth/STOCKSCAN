package com.stockscanner.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.stockscanner.viewmodel.SplashDestination
import com.stockscanner.viewmodel.SplashViewModel

@Composable
fun SplashScreen(
    viewModel: SplashViewModel,
    onGoDashboard: () -> Unit,
    onGoConnect: () -> Unit
) {
    val state by viewModel.destination.collectAsState()
    LaunchedEffect(state) {
        when (state) {
            SplashDestination.DASHBOARD -> onGoDashboard()
            SplashDestination.CONNECT -> onGoConnect()
            SplashDestination.LOADING -> Unit
        }
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("📈", style = MaterialTheme.typography.displayMedium)
        Text("Stock Pattern Scanner", style = MaterialTheme.typography.headlineSmall)
        CircularProgressIndicator()
    }
}
