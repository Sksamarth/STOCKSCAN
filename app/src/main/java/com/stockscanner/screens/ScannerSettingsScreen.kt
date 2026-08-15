package com.stockscanner.screens

import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.stockscanner.model.Timeframe
import com.stockscanner.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScannerSettingsScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {
    val state by viewModel.state.collectAsState()
    val settings = state.settings
    var expanded by remember { mutableStateOf(false) }
    var watchlistExpanded by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scanner Settings", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(androidx.compose.material.icons.Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Pattern Selection Group
            SettingsGroup(title = "Detection Patterns", icon = Icons.Default.Analytics) {
                SettingSwitch("Hammer", settings.hammerEnabled) { viewModel.setPatternEnabled(hammer = it) }
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                SettingSwitch("Inverted Hammer", settings.invertedHammerEnabled) { viewModel.setPatternEnabled(inverted = it) }
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                SettingSwitch("Pin Bar", settings.pinBarEnabled) { viewModel.setPatternEnabled(pin = it) }
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                SettingSwitch("Doji", settings.dojiEnabled) { viewModel.setPatternEnabled(doji = it) }
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                SettingSwitch("Shooting Star", settings.shootingStarEnabled) { viewModel.setPatternEnabled(shootingStar = it) }
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                SettingSwitch("Red Candle", settings.redCandleEnabled) { viewModel.setPatternEnabled(red = it) }
            }

            // Custom EMA Crossover Group
            SettingsGroup(title = "Custom EMA Crossover", icon = Icons.Default.Analytics) {
                SettingSwitch("Enable EMA Crossover", settings.emaCrossoverEnabled) { 
                    viewModel.setPatternEnabled(emaCross = it) 
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                var fastInput by remember(settings.fastEmaPeriod) { mutableStateOf(settings.fastEmaPeriod.toString()) }
                var slowInput by remember(settings.slowEmaPeriod) { mutableStateOf(settings.slowEmaPeriod.toString()) }
                val fastVal = fastInput.toIntOrNull() ?: 0
                val slowVal = slowInput.toIntOrNull() ?: 0
                val isError = fastVal >= slowVal || fastVal <= 0 || slowVal <= 0

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    OutlinedTextField(
                        value = fastInput,
                        onValueChange = { 
                            fastInput = it
                            it.toIntOrNull()?.let { v -> if (v < slowVal) viewModel.setEmaPeriods(v, slowVal) }
                        },
                        label = { Text("Fast EMA") },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        isError = isError
                    )
                    OutlinedTextField(
                        value = slowInput,
                        onValueChange = { 
                            slowInput = it
                            it.toIntOrNull()?.let { v -> if (v > fastVal) viewModel.setEmaPeriods(fastVal, v) }
                        },
                        label = { Text("Slow EMA") },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        isError = isError
                    )
                }
                
                if (isError) {
                    Text(
                        text = "Fast EMA period must be smaller than the Slow EMA period.",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // MACD Crossover Group
            SettingsGroup(title = "MACD Crossover", icon = Icons.Default.Analytics) {
                SettingSwitch("Enable MACD Crossover", settings.macdCrossoverEnabled) { 
                    viewModel.setPatternEnabled(macdCross = it) 
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                var fastInput by remember(settings.macdFastPeriod) { mutableStateOf(settings.macdFastPeriod.toString()) }
                var slowInput by remember(settings.macdSlowPeriod) { mutableStateOf(settings.macdSlowPeriod.toString()) }
                var signalInput by remember(settings.macdSignalPeriod) { mutableStateOf(settings.macdSignalPeriod.toString()) }

                val fastVal = fastInput.toIntOrNull() ?: 0
                val slowVal = slowInput.toIntOrNull() ?: 0
                val signalVal = signalInput.toIntOrNull() ?: 0
                val isError = fastVal >= slowVal || fastVal <= 0 || slowVal <= 0 || signalVal <= 0

                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        OutlinedTextField(
                            value = fastInput,
                            onValueChange = { 
                                fastInput = it
                                it.toIntOrNull()?.let { v -> if (v < slowVal) viewModel.setMacdPeriods(v, slowVal, signalVal) }
                            },
                            label = { Text("Fast Period") },
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(12.dp),
                            isError = isError
                        )
                        OutlinedTextField(
                            value = slowInput,
                            onValueChange = { 
                                slowInput = it
                                it.toIntOrNull()?.let { v -> if (v > fastVal) viewModel.setMacdPeriods(fastVal, v, signalVal) }
                            },
                            label = { Text("Slow Period") },
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(12.dp),
                            isError = isError
                        )
                    }
                    OutlinedTextField(
                        value = signalInput,
                        onValueChange = { 
                            signalInput = it
                            it.toIntOrNull()?.let { v -> viewModel.setMacdPeriods(fastVal, slowVal, v) }
                        },
                        label = { Text("Signal Period") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        isError = isError
                    )
                }
                
                if (isError) {
                    Text(
                        text = "Invalid MACD parameters.",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // Range Breakout Group
            SettingsGroup(title = "Range Breakout", icon = Icons.Default.Analytics) {
                SettingSwitch("Enable Range Breakout", settings.breakoutEnabled) { 
                    viewModel.setPatternEnabled(breakout = it) 
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                var startInput by remember(settings.breakoutStartTime) { mutableStateOf(settings.breakoutStartTime) }
                var endInput by remember(settings.breakoutEndTime) { mutableStateOf(settings.breakoutEndTime) }
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    OutlinedTextField(
                        value = startInput,
                        onValueChange = { 
                            startInput = it
                            if (it.length == 5) viewModel.setBreakoutSettings(it, endInput, settings.breakoutType)
                        },
                        label = { Text("Start Time (HH:mm)") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        placeholder = { Text("09:15") }
                    )
                    OutlinedTextField(
                        value = endInput,
                        onValueChange = { 
                            endInput = it
                            if (it.length == 5) viewModel.setBreakoutSettings(startInput, it, settings.breakoutType)
                        },
                        label = { Text("End Time (HH:mm)") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        placeholder = { Text("09:45") }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text("Breakout Type", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val types = listOf("HIGH", "LOW", "BOTH")
                    types.forEach { type ->
                        androidx.compose.material3.FilterChip(
                            selected = settings.breakoutType == type,
                            onClick = { viewModel.setBreakoutSettings(startInput, endInput, type) },
                            label = { Text(type) }
                        )
                    }
                }
            }

            // Volume Spikers Group
            SettingsGroup(title = "Volume Spikers", icon = Icons.Default.Analytics) {
                SettingSwitch("Enable Volume Spike", settings.volumeSpikeEnabled) { 
                    viewModel.setPatternEnabled(volSpike = it) 
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                var multiplierInput by remember(settings.volumeSpikeMultiplier) { 
                    mutableStateOf(settings.volumeSpikeMultiplier.toString()) 
                }
                var periodInput by remember(settings.volumeSpikePeriod) { 
                    mutableStateOf(settings.volumeSpikePeriod.toString()) 
                }
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    OutlinedTextField(
                        value = multiplierInput,
                        onValueChange = { 
                            multiplierInput = it
                            it.toDoubleOrNull()?.let { v -> 
                                viewModel.setVolumeSpikeSettings(v, periodInput.toIntOrNull() ?: settings.volumeSpikePeriod) 
                            }
                        },
                        label = { Text("Multiplier (e.g. 2.0)") },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = periodInput,
                        onValueChange = { 
                            periodInput = it
                            it.toIntOrNull()?.let { v -> 
                                viewModel.setVolumeSpikeSettings(multiplierInput.toDoubleOrNull() ?: settings.volumeSpikeMultiplier, v) 
                            }
                        },
                        label = { Text("Period (Avg)") },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            // Gap Detection Group
            SettingsGroup(title = "Gap Detection", icon = Icons.Default.Analytics) {
                SettingSwitch("Enable Gap Detection", settings.gapEnabled) { 
                    viewModel.setPatternEnabled(gap = it) 
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                var gapInput by remember(settings.gapPercentage) { mutableStateOf(settings.gapPercentage.toString()) }
                
                OutlinedTextField(
                    value = gapInput,
                    onValueChange = { 
                        gapInput = it
                        it.toDoubleOrNull()?.let { v -> viewModel.setGapSettings(v, settings.gapDirection) }
                    },
                    label = { Text("Min Gap Percentage (%)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))
                Text("Gap Direction", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val directions = listOf("UP", "DOWN", "BOTH")
                    directions.forEach { dir ->
                        androidx.compose.material3.FilterChip(
                            selected = settings.gapDirection == dir,
                            onClick = { viewModel.setGapSettings(settings.gapPercentage, dir) },
                            label = { Text(dir) }
                        )
                    }
                }
            }

            // Volume Spikers Group
            SettingsGroup(title = "Volume Spikers", icon = Icons.Default.Analytics) {
                SettingSwitch("Enable Volume Spike", settings.volumeSpikeEnabled) { 
                    viewModel.setPatternEnabled(volSpike = it) 
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                var multiplierInput by remember(settings.volumeSpikeMultiplier) { 
                    mutableStateOf(settings.volumeSpikeMultiplier.toString()) 
                }
                var periodInput by remember(settings.volumeSpikePeriod) { 
                    mutableStateOf(settings.volumeSpikePeriod.toString()) 
                }
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    OutlinedTextField(
                        value = multiplierInput,
                        onValueChange = { 
                            multiplierInput = it
                            it.toDoubleOrNull()?.let { v -> 
                                viewModel.setVolumeSpikeSettings(v, periodInput.toIntOrNull() ?: settings.volumeSpikePeriod) 
                            }
                        },
                        label = { Text("Multiplier (e.g. 2.0)") },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = periodInput,
                        onValueChange = { 
                            periodInput = it
                            it.toIntOrNull()?.let { v -> 
                                viewModel.setVolumeSpikeSettings(multiplierInput.toDoubleOrNull() ?: settings.volumeSpikeMultiplier, v) 
                            }
                        },
                        label = { Text("Period (Avg)") },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            // Scanner Configuration Group
            SettingsGroup(title = "Scanner Config", icon = Icons.Default.Timer) {
                Text(
                    "Timeframe",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                    OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable),
                        value = settings.timeframe.label,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        Timeframe.entries.forEach { item ->
                            DropdownMenuItem(
                                text = { Text(item.label) },
                                onClick = {
                                    viewModel.setTimeframe(item)
                                    expanded = false
                                }
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    "Watchlist Type",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                ExposedDropdownMenuBox(expanded = watchlistExpanded, onExpandedChange = { watchlistExpanded = !watchlistExpanded }) {
                    OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable),
                        value = settings.watchlistType,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = watchlistExpanded) },
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = watchlistExpanded,
                        onDismissRequest = { watchlistExpanded = false }
                    ) {
                        val baseOptions = listOf(
                            "NIFTY_50", 
                            "NIFTY_NEXT_50", 
                            "NIFTY_100", 
                            "NIFTY_BANK", 
                            "NIFTY_500", 
                            "NIFTY_1000",
                            "FO_STOCKS", 
                            "ALL", 
                            "CUSTOM"
                        )
                        val allOptions = baseOptions + state.customWatchlists
                        
                        allOptions.forEach { item ->
                            DropdownMenuItem(
                                text = { Text(item) },
                                onClick = {
                                    viewModel.setWatchlistType(item)
                                    watchlistExpanded = false
                                }
                            )
                        }
                    }
                }
            }

            // Volume Spikers Group
            SettingsGroup(title = "Volume Spikers", icon = Icons.Default.Analytics) {
                SettingSwitch("Enable Volume Spike", settings.volumeSpikeEnabled) { 
                    viewModel.setPatternEnabled(volSpike = it) 
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                var multiplierInput by remember(settings.volumeSpikeMultiplier) { 
                    mutableStateOf(settings.volumeSpikeMultiplier.toString()) 
                }
                var periodInput by remember(settings.volumeSpikePeriod) { 
                    mutableStateOf(settings.volumeSpikePeriod.toString()) 
                }
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    OutlinedTextField(
                        value = multiplierInput,
                        onValueChange = { 
                            multiplierInput = it
                            it.toDoubleOrNull()?.let { v -> 
                                viewModel.setVolumeSpikeSettings(v, periodInput.toIntOrNull() ?: settings.volumeSpikePeriod) 
                            }
                        },
                        label = { Text("Multiplier (e.g. 2.0)") },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = periodInput,
                        onValueChange = { 
                            periodInput = it
                            it.toIntOrNull()?.let { v -> 
                                viewModel.setVolumeSpikeSettings(multiplierInput.toDoubleOrNull() ?: settings.volumeSpikeMultiplier, v) 
                            }
                        },
                        label = { Text("Period (Avg)") },
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            // Notifications Group
            SettingsGroup(title = "Alerts & Notifications", icon = Icons.Default.Notifications) {
                SettingSwitch("Enable Notifications", settings.notificationsEnabled) {
                    viewModel.setNotifications(it, settings.soundEnabled, settings.vibrationEnabled)
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                SettingSwitch("Sound Alerts", settings.soundEnabled) {
                    viewModel.setNotifications(settings.notificationsEnabled, it, settings.vibrationEnabled)
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                SettingSwitch("Vibration", settings.vibrationEnabled) {
                    viewModel.setNotifications(settings.notificationsEnabled, settings.soundEnabled, it)
                }
            }
        }
    }
}

@Composable
fun SettingsGroup(title: String, icon: ImageVector, content: @Composable ColumnScope.() -> Unit) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.size(8.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                content()
            }
        }
    }
}

@Composable
private fun SettingSwitch(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = onChange)
    }
}
