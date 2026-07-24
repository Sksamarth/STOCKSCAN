package com.stockscanner.viewmodel;

import androidx.lifecycle.ViewModel;
import com.stockscanner.notification.StockNotificationManager;
import com.stockscanner.repository.ScanRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.io.IOException;
import javax.inject.Inject;
import kotlinx.coroutines.flow.StateFlow;
import retrofit2.HttpException;
import java.time.LocalDate;
import kotlinx.coroutines.flow.SharedFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/stockscanner/viewmodel/ScanMode;", "", "(Ljava/lang/String;I)V", "PATTERN", "CUSTOM_MOVEMENT", "app_debug"})
public enum ScanMode {
    /*public static final*/ PATTERN /* = new PATTERN() */,
    /*public static final*/ CUSTOM_MOVEMENT /* = new CUSTOM_MOVEMENT() */;
    
    ScanMode() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.stockscanner.viewmodel.ScanMode> getEntries() {
        return null;
    }
}