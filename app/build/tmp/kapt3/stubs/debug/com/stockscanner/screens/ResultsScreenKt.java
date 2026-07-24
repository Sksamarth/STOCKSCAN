package com.stockscanner.screens;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.ExposedDropdownMenuDefaults;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import com.stockscanner.model.PatternType;
import com.stockscanner.model.ScanResult;
import com.stockscanner.repository.PredefinedWatchlists;
import com.stockscanner.utils.DateTimeUtils;
import com.stockscanner.viewmodel.ResultSort;
import com.stockscanner.viewmodel.ResultsViewModel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007\u001a\u001e\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a\u001e\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a\u0013\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015"}, d2 = {"CustomMovementResultCard", "", "item", "Lcom/stockscanner/model/ScanResult;", "onAddToWatchlist", "Lkotlin/Function0;", "PriceDetail", "label", "", "value", "", "ResultCard", "ResultsScreen", "viewModel", "Lcom/stockscanner/viewmodel/ResultsViewModel;", "onBack", "getPatternColor", "Landroidx/compose/ui/graphics/Color;", "type", "Lcom/stockscanner/model/PatternType;", "(Lcom/stockscanner/model/PatternType;)J", "app_debug"})
public final class ResultsScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class, androidx.compose.material.ExperimentalMaterialApi.class})
    @androidx.compose.runtime.Composable()
    public static final void ResultsScreen(@org.jetbrains.annotations.NotNull()
    com.stockscanner.viewmodel.ResultsViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ResultCard(com.stockscanner.model.ScanResult item, kotlin.jvm.functions.Function0<kotlin.Unit> onAddToWatchlist) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void PriceDetail(@org.jetbrains.annotations.NotNull()
    java.lang.String label, double value) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void CustomMovementResultCard(com.stockscanner.model.ScanResult item, kotlin.jvm.functions.Function0<kotlin.Unit> onAddToWatchlist) {
    }
    
    public static final long getPatternColor(@org.jetbrains.annotations.NotNull()
    com.stockscanner.model.PatternType type) {
        return 0L;
    }
}