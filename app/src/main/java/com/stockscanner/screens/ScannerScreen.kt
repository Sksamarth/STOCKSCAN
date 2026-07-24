package com.stockscanner.screens

import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stockscanner.viewmodel.ScannerViewModel
import com.stockscanner.viewmodel.ScannerUiEvent
import com.stockscanner.viewmodel.ScanMode
import com.stockscanner.viewmodel.MovementDirection
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScannerScreen(
    viewModel: ScannerViewModel,
    onShowResults: () -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val scrollState = rememberScrollState()
    var showDatePicker by remember { mutableStateOf(false) }
    var datePickerType by remember { mutableStateOf("TARGET") } // TARGET, START, END

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = when(datePickerType) {
            "START" -> state.startDate
            "END" -> state.endDate
            else -> state.selectedDate
        }.atStartOfDay(com.stockscanner.utils.DateTimeUtils.istZone).toInstant().toEpochMilli()
    )

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is ScannerUiEvent.NavigateToResults -> onShowResults()
            }
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val date = Instant.ofEpochMilli(millis).atZone(com.stockscanner.utils.DateTimeUtils.istZone).toLocalDate()
                        when(datePickerType) {
                            "START" -> viewModel.setStartDate(date)
                            "END" -> viewModel.setEndDate(date)
                            else -> viewModel.onDateSelected(date)
                        }
                    }
                    showDatePicker = false
                }) { Text("Confirm") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Market Scanner", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(8.dp))

            // Mode Selector
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier.fillMaxWidth()
            ) {
                SegmentedButton(
                    selected = state.scanMode == ScanMode.PATTERN,
                    onClick = { viewModel.setScanMode(ScanMode.PATTERN) },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
                ) {
                    Text("Deep Pattern")
                }
                SegmentedButton(
                    selected = state.scanMode == ScanMode.CUSTOM_MOVEMENT,
                    onClick = { viewModel.setScanMode(ScanMode.CUSTOM_MOVEMENT) },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
                ) {
                    Text("Custom Movement")
                }
            }

            if (state.scanMode == ScanMode.PATTERN) {
                // Date Selection Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { 
                            if (!state.loading) {
                                datePickerType = "TARGET"
                                showDatePicker = true 
                            }
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.CalendarMonth, null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.size(12.dp))
                        Column {
                            Text("Target Scan Date & Timeframe", style = MaterialTheme.typography.labelSmall)
                            Text(
                                text = "${state.selectedDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))} • ${state.activeTimeframe}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(Modifier.weight(1f))
                        if (!state.loading) {
                            Text("Change", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            } else {
                // Custom Movement Parameters
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        ParameterCard(
                            modifier = Modifier.weight(1f),
                            label = "Start Date",
                            value = state.startDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy")),
                            onClick = {
                                if (!state.loading) {
                                    datePickerType = "START"
                                    showDatePicker = true
                                }
                            }
                        )
                        ParameterCard(
                            modifier = Modifier.weight(1f),
                            label = "End Date",
                            value = state.endDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy")),
                            onClick = {
                                if (!state.loading) {
                                    datePickerType = "END"
                                    showDatePicker = true
                                }
                            }
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        var universeExpanded by remember { mutableStateOf(false) }
                        ExposedDropdownMenuBox(
                            expanded = universeExpanded,
                            onExpandedChange = { universeExpanded = !universeExpanded },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            OutlinedTextField(
                                value = state.stockUniverse,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Universe") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = universeExpanded) },
                                modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable),
                                shape = RoundedCornerShape(12.dp),
                                enabled = !state.loading
                            )
                            ExposedDropdownMenu(
                                expanded = universeExpanded,
                                onDismissRequest = { universeExpanded = false }
                            ) {
                                listOf("NIFTY_50", "NIFTY_100", "NIFTY_200", "NIFTY_500", "FO_STOCKS", "CUSTOM").forEach { type ->
                                    DropdownMenuItem(
                                        text = { Text(type) },
                                        onClick = {
                                            viewModel.setStockUniverse(type)
                                            universeExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Movement Filter", style = MaterialTheme.typography.labelMedium)
                            Switch(
                                checked = state.movementEnabled,
                                onCheckedChange = viewModel::setMovementEnabled,
                                enabled = !state.loading
                            )
                        }

                        androidx.compose.animation.AnimatedVisibility(visible = state.movementEnabled) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(top = 8.dp)) {
                                OutlinedTextField(
                                    value = state.percentage,
                                    onValueChange = viewModel::setPercentage,
                                    label = { Text("Percentage (%)") },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
                                    singleLine = true,
                                    enabled = !state.loading
                                )

                                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                                    MovementDirection.entries.forEachIndexed { index, direction ->
                                        SegmentedButton(
                                            selected = state.movementDirection == direction,
                                            onClick = { viewModel.setMovementDirection(direction) },
                                            shape = SegmentedButtonDefaults.itemShape(index = index, count = MovementDirection.entries.size),
                                            enabled = !state.loading
                                        ) {
                                            Text(direction.label.split(" ").last())
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Volume Filter Section
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Volume Filter", style = MaterialTheme.typography.labelMedium)
                            Switch(
                                checked = state.volumeEnabled,
                                onCheckedChange = viewModel::setVolumeEnabled,
                                enabled = !state.loading
                            )
                        }
                        
                        androidx.compose.animation.AnimatedVisibility(visible = state.volumeEnabled) {
                            OutlinedTextField(
                                value = state.targetVolume,
                                onValueChange = viewModel::setTargetVolume,
                                label = { Text("Minimum Volume") },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
                                singleLine = true,
                                enabled = !state.loading
                            )
                        }
                    }

                    Column {
                        Text("Movement Direction", style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(start = 4.dp, bottom = 4.dp))
                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            MovementDirection.entries.forEachIndexed { index, direction ->
                                SegmentedButton(
                                    selected = state.movementDirection == direction,
                                    onClick = { viewModel.setMovementDirection(direction) },
                                    shape = SegmentedButtonDefaults.itemShape(index = index, count = MovementDirection.entries.size),
                                    enabled = !state.loading
                                ) {
                                    Text(direction.label.split(" ").last())
                                }
                            }
                        }
                    }
                }
            }

            // Scanner Status Visualization
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .background(
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (state.loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(110.dp),
                        strokeWidth = 6.dp,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        strokeCap = StrokeCap.Round
                    )
                }
                
                Icon(
                    imageVector = if (state.loading) Icons.Default.Radar else Icons.Default.Analytics,
                    contentDescription = null,
                    modifier = Modifier.size(56.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (state.loading) "Scanning Market..." else "Scanner Ready",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (state.scanMode == ScanMode.PATTERN) 
                        "Analyzing for patterns on ${state.selectedDate.format(DateTimeFormatter.ofPattern("MMM dd"))}"
                        else "Scanning movements from ${state.startDate.format(DateTimeFormatter.ofPattern("MMM dd"))} to ${state.endDate.format(DateTimeFormatter.ofPattern("MMM dd"))}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Progress Section
            AnimatedVisibility(
                visible = state.loading || !state.message.isNullOrBlank(),
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (state.loading) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    "Processing stocks...",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                Text(
                                    "Live",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.error,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            LinearProgressIndicator(
                                modifier = Modifier.fillMaxWidth(),
                                strokeCap = StrokeCap.Round
                            )
                        }

                        // Terminal Style Log
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(80.dp)
                                .background(Color.Black, RoundedCornerShape(8.dp))
                                .padding(12.dp)
                                .verticalScroll(scrollState)
                        ) {
                            Text(
                                text = state.message ?: "Select parameters and click Initialize.",
                                color = Color(0xFF00FF00),
                                fontFamily = FontFamily.Monospace,
                                fontSize = 11.sp,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }

            // Action Buttons
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (!state.loading) {
                    Button(
                        onClick = { viewModel.runScan() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Icon(Icons.Default.Radar, null)
                        Spacer(Modifier.size(8.dp))
                        Text("Initialize Deep Scan", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Button(
                        onClick = { viewModel.stopScan() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Icon(Icons.Default.Stop, null)
                        Spacer(Modifier.size(8.dp))
                        Text("Stop Scan", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }

                if (state.loading) {
                    Text(
                        text = "Do not close the app while scanning",
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ParameterCard(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        }
    }
}
