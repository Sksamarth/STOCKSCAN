package com.stockscanner.viewmodel;

import com.stockscanner.repository.PredefinedWatchlists;
import androidx.lifecycle.ViewModel;
import com.stockscanner.model.ScanResult;
import com.stockscanner.repository.ScanRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.io.IOException;
import javax.inject.Inject;
import kotlinx.coroutines.flow.StateFlow;
import retrofit2.HttpException;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/stockscanner/viewmodel/ResultSort;", "", "(Ljava/lang/String;I)V", "ALPHABETICAL", "PRICE", "PATTERN", "DETECTION_TIME", "app_debug"})
public enum ResultSort {
    /*public static final*/ ALPHABETICAL /* = new ALPHABETICAL() */,
    /*public static final*/ PRICE /* = new PRICE() */,
    /*public static final*/ PATTERN /* = new PATTERN() */,
    /*public static final*/ DETECTION_TIME /* = new DETECTION_TIME() */;
    
    ResultSort() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.stockscanner.viewmodel.ResultSort> getEntries() {
        return null;
    }
}