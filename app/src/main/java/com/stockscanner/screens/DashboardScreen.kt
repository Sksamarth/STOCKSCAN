package com.stockscanner.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stockscanner.viewmodel.DashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    onOpenScanner: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenResults: () -> Unit,
    onOpenWatchlist: () -> Unit,
    onLogout: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scanner Dashboard", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = onOpenResults) {
                        Icon(Icons.Default.Notifications, contentDescription = "Alerts")
                    }
                    IconButton(onClick = { viewModel.logout { onLogout() } }) {
                        Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Logout")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Broker Info Card
            item {
                SummaryCard(
                    userName = state.userName,
                    status = if (state.isConnected) "Active" else "Disconnected",
                    date = state.today,
                    lastScan = state.lastScanTime
                )
            }

            // Update Notification
            if (state.updateUrl != null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                        shape = RoundedCornerShape(16.dp),
                        onClick = { viewModel.openUpdateLink() }
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Default.Notifications, null, tint = MaterialTheme.colorScheme.onErrorContainer)
                            Column(modifier = Modifier.weight(1f)) {
                                Text("New Version Available!", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onErrorContainer)
                                Text("Tap here to download and update your app.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onErrorContainer)
                            }
                        }
                    }
                }
            }

            // Stats Section
            item {
                Text(
                    "Market Insights Today",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "Hammer",
                            count = state.hammerCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFF4CAF50)
                        )
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "Pin Bar",
                            count = state.pinBarCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFF2196F3)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "Inv Hammer",
                            count = state.invertedHammerCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFFFF9800)
                        )
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "Shoot Star",
                            count = state.shootingStarCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFFFF5722)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "5m Red",
                            count = state.firstFiveRedCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFFF44336)
                        )
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "EMA Cross",
                            count = state.emaCrossoverCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFF673AB7)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "MACD Cross",
                            count = state.macdCrossoverCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFF009688)
                        )
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "Breakout",
                            count = state.breakoutCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFFE91E63)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "Gap Up/Dn",
                            count = state.gapCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFFFF9800)
                        )
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "Vol Spike",
                            count = state.volumeSpikeCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFF03A9F4)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        StatItem(
                            modifier = Modifier.weight(1f),
                            label = "5m Red",
                            count = state.firstFiveRedCount.toString(),
                            icon = Icons.Default.Analytics,
                            color = Color(0xFFF44336)
                        )
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            // Quick Actions
            item {
                Text(
                    "Quick Controls",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ActionCard(
                        title = "Live Pattern Scanner",
                        subtitle = "Scan markets for real-time patterns",
                        icon = Icons.Default.PlayArrow,
                        color = MaterialTheme.colorScheme.primary,
                        onClick = onOpenScanner
                    )
                    
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        SmallActionCard(
                            modifier = Modifier.weight(1f),
                            title = "Settings",
                            icon = Icons.Default.Settings,
                            onClick = onOpenSettings
                        )
                        SmallActionCard(
                            modifier = Modifier.weight(1f),
                            title = "Watchlist",
                            icon = Icons.Default.Visibility,
                            onClick = onOpenWatchlist
                        )
                        SmallActionCard(
                            modifier = Modifier.weight(1f),
                            title = "History",
                            icon = Icons.Default.History,
                            onClick = onOpenResults
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SummaryCard(userName: String, status: String, date: String, lastScan: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.tertiary
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.2f),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            Icons.Default.AccountCircle,
                            null,
                            modifier = Modifier.padding(8.dp),
                            tint = Color.White
                        )
                    }
                    Column {
                        Text(userName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Live Market Data Enabled", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                    }
                }
                
                Spacer(Modifier.height(24.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    InfoLabel(label = "Market Date", value = date)
                    InfoLabel(label = "Last Active", value = lastScan)
                    InfoLabel(label = "Account", value = status)
                }
            }
        }
    }
}

@Composable
fun InfoLabel(label: String, value: String) {
    Column {
        Text(label, color = Color.White.copy(alpha = 0.7f), fontSize = 10.sp)
        Text(value, color = Color.White, fontWeight = FontWeight.Medium, fontSize = 14.sp)
    }
}

@Composable
fun StatItem(modifier: Modifier, label: String, count: String, icon: ImageVector, color: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(color.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, modifier = Modifier.size(20.dp), tint = color)
            }
            Column {
                Text(count, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun ActionCard(title: String, subtitle: String, icon: ImageVector, color: Color, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(color, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = Color.White)
            }
            Spacer(Modifier.size(16.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(subtitle, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun SmallActionCard(modifier: Modifier, title: String, icon: ImageVector, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, null, modifier = Modifier.size(24.dp), tint = MaterialTheme.colorScheme.primary)
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}
