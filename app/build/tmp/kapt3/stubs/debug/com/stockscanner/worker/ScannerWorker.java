package com.stockscanner.worker;

import android.content.Context;
import androidx.hilt.work.HiltWorker;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.stockscanner.notification.StockNotificationManager;
import com.stockscanner.repository.ScanRepository;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import java.io.IOException;
import retrofit2.HttpException;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B;\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/stockscanner/worker/ScannerWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "scanRepository", "Lcom/stockscanner/repository/ScanRepository;", "authRepository", "Lcom/stockscanner/repository/AuthRepository;", "notificationManager", "Lcom/stockscanner/notification/StockNotificationManager;", "scheduler", "Lcom/stockscanner/worker/ScannerWorkScheduler;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/stockscanner/repository/ScanRepository;Lcom/stockscanner/repository/AuthRepository;Lcom/stockscanner/notification/StockNotificationManager;Lcom/stockscanner/worker/ScannerWorkScheduler;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
@androidx.hilt.work.HiltWorker()
public final class ScannerWorker extends androidx.work.CoroutineWorker {
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.repository.ScanRepository scanRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.notification.StockNotificationManager notificationManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stockscanner.worker.ScannerWorkScheduler scheduler = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_FIVE_MINUTE_LOOP = "five_minute_loop";
    @org.jetbrains.annotations.NotNull()
    public static final com.stockscanner.worker.ScannerWorker.Companion Companion = null;
    
    @dagger.assisted.AssistedInject()
    public ScannerWorker(@dagger.assisted.Assisted()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context, @dagger.assisted.Assisted()
    @org.jetbrains.annotations.NotNull()
    androidx.work.WorkerParameters params, @org.jetbrains.annotations.NotNull()
    com.stockscanner.repository.ScanRepository scanRepository, @org.jetbrains.annotations.NotNull()
    com.stockscanner.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.stockscanner.notification.StockNotificationManager notificationManager, @org.jetbrains.annotations.NotNull()
    com.stockscanner.worker.ScannerWorkScheduler scheduler) {
        super(null, null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super androidx.work.ListenableWorker.Result> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/stockscanner/worker/ScannerWorker$Companion;", "", "()V", "KEY_FIVE_MINUTE_LOOP", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}