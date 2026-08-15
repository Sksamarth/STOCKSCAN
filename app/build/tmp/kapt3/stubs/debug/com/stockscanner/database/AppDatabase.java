package com.stockscanner.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.stockscanner.dao.NotificationHistoryDao;
import com.stockscanner.dao.ScanResultDao;
import com.stockscanner.dao.UserPreferenceDao;
import com.stockscanner.dao.WatchlistDao;
import com.stockscanner.entity.NotificationHistoryEntity;
import com.stockscanner.entity.ScanResultEntity;
import com.stockscanner.entity.UserPreferenceEntity;
import com.stockscanner.entity.WatchlistStockEntity;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&\u00a8\u0006\u000b"}, d2 = {"Lcom/stockscanner/database/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "notificationHistoryDao", "Lcom/stockscanner/dao/NotificationHistoryDao;", "scanResultDao", "Lcom/stockscanner/dao/ScanResultDao;", "userPreferenceDao", "Lcom/stockscanner/dao/UserPreferenceDao;", "watchlistDao", "Lcom/stockscanner/dao/WatchlistDao;", "app_debug"})
@androidx.room.Database(entities = {com.stockscanner.entity.WatchlistStockEntity.class, com.stockscanner.entity.ScanResultEntity.class, com.stockscanner.entity.NotificationHistoryEntity.class, com.stockscanner.entity.UserPreferenceEntity.class}, version = 14, exportSchema = false)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.stockscanner.dao.WatchlistDao watchlistDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.stockscanner.dao.ScanResultDao scanResultDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.stockscanner.dao.NotificationHistoryDao notificationHistoryDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.stockscanner.dao.UserPreferenceDao userPreferenceDao();
}