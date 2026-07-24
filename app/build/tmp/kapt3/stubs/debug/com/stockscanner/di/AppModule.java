package com.stockscanner.di;

import android.content.Context;
import androidx.room.Room;
import com.stockscanner.dao.NotificationHistoryDao;
import com.stockscanner.dao.ScanResultDao;
import com.stockscanner.dao.UserPreferenceDao;
import com.stockscanner.dao.WatchlistDao;
import com.stockscanner.database.AppDatabase;
import com.stockscanner.network.YahooFinanceApi;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.concurrent.TimeUnit;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0007J\b\u0010\u000e\u001a\u00020\nH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0004H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0004H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0004H\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nH\u0007\u00a8\u0006\u0017"}, d2 = {"Lcom/stockscanner/di/AppModule;", "", "()V", "provideDatabase", "Lcom/stockscanner/database/AppDatabase;", "context", "Landroid/content/Context;", "provideGitHubApi", "Lcom/stockscanner/network/GitHubApi;", "client", "Lokhttp3/OkHttpClient;", "provideNotificationHistoryDao", "Lcom/stockscanner/dao/NotificationHistoryDao;", "db", "provideOkHttpClient", "provideScanResultDao", "Lcom/stockscanner/dao/ScanResultDao;", "provideUserPreferenceDao", "Lcom/stockscanner/dao/UserPreferenceDao;", "provideWatchlistDao", "Lcom/stockscanner/dao/WatchlistDao;", "provideYahooFinanceApi", "Lcom/stockscanner/network/YahooFinanceApi;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.stockscanner.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.database.AppDatabase provideDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.dao.WatchlistDao provideWatchlistDao(@org.jetbrains.annotations.NotNull()
    com.stockscanner.database.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.dao.ScanResultDao provideScanResultDao(@org.jetbrains.annotations.NotNull()
    com.stockscanner.database.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.dao.NotificationHistoryDao provideNotificationHistoryDao(@org.jetbrains.annotations.NotNull()
    com.stockscanner.database.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.dao.UserPreferenceDao provideUserPreferenceDao(@org.jetbrains.annotations.NotNull()
    com.stockscanner.database.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final okhttp3.OkHttpClient provideOkHttpClient() {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.network.YahooFinanceApi provideYahooFinanceApi(@org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient client) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.stockscanner.network.GitHubApi provideGitHubApi(@org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient client) {
        return null;
    }
}