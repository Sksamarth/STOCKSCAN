package com.stockscanner

import android.Manifest
import android.content.pm.PackageManager
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.stockscanner.navigation.StockScannerNavHost
import com.stockscanner.ui.theme.StockScannerTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.launch

object OAuthCallbackBus {
    val codes = MutableSharedFlow<String>(
        replay = 0,
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
}

object AppIntentBus {
    val openResultsRequests = MutableSharedFlow<Unit>(
        replay = 0,
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private var openResultsOnLaunch: Boolean = false
    
    @javax.inject.Inject
    lateinit var authRepository: com.stockscanner.repository.AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestNotificationPermissionIfNeeded()
        openResultsOnLaunch = intent?.getBooleanExtra("open_results", false) == true
        intent?.let { CoroutineScope(Dispatchers.IO).launch { authRepository.handleDeepLink(it) } }
        handleOauthCallback(intent?.data)
        setContent {
            StockScannerTheme {
                StockScannerNavHost(openResultsOnLaunch = openResultsOnLaunch)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        openResultsOnLaunch = intent.getBooleanExtra("open_results", false)
        if (openResultsOnLaunch) {
            AppIntentBus.openResultsRequests.tryEmit(Unit)
        }
        CoroutineScope(Dispatchers.IO).launch { authRepository.handleDeepLink(intent) }
        handleOauthCallback(intent.data)
    }

    private fun handleOauthCallback(uri: Uri?) {
        val code = uri?.getQueryParameter("code")
        if (!code.isNullOrBlank()) {
            OAuthCallbackBus.codes.tryEmit(code)
        }
    }

    private fun requestNotificationPermissionIfNeeded() {
        if (android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.TIRAMISU) return
        val granted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.POST_NOTIFICATIONS
        ) == PackageManager.PERMISSION_GRANTED
        if (!granted) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                1001
            )
        }
    }
}
