package com.stockscanner.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import com.stockscanner.viewmodel.SettingsViewModel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007\u001a\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007\u001a\u001e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007\u001a\u001e\u0010\f\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007\u00a8\u0006\u000e"}, d2 = {"BrowseStocksContent", "", "state", "Lcom/stockscanner/viewmodel/SettingsUiState;", "viewModel", "Lcom/stockscanner/viewmodel/SettingsViewModel;", "MyWatchlistContent", "WatchlistCard", "item", "Lcom/stockscanner/entity/WatchlistStockEntity;", "onRemove", "Lkotlin/Function0;", "WatchlistScreen", "onBack", "app_debug"})
public final class WatchlistScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void WatchlistScreen(@org.jetbrains.annotations.NotNull()
    com.stockscanner.viewmodel.SettingsViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void MyWatchlistContent(@org.jetbrains.annotations.NotNull()
    com.stockscanner.viewmodel.SettingsUiState state, @org.jetbrains.annotations.NotNull()
    com.stockscanner.viewmodel.SettingsViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void BrowseStocksContent(@org.jetbrains.annotations.NotNull()
    com.stockscanner.viewmodel.SettingsUiState state, @org.jetbrains.annotations.NotNull()
    com.stockscanner.viewmodel.SettingsViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void WatchlistCard(@org.jetbrains.annotations.NotNull()
    com.stockscanner.entity.WatchlistStockEntity item, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRemove) {
    }
}