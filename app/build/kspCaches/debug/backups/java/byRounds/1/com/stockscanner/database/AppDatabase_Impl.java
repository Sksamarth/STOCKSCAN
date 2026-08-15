package com.stockscanner.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.stockscanner.dao.NotificationHistoryDao;
import com.stockscanner.dao.NotificationHistoryDao_Impl;
import com.stockscanner.dao.ScanResultDao;
import com.stockscanner.dao.ScanResultDao_Impl;
import com.stockscanner.dao.UserPreferenceDao;
import com.stockscanner.dao.UserPreferenceDao_Impl;
import com.stockscanner.dao.WatchlistDao;
import com.stockscanner.dao.WatchlistDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile WatchlistDao _watchlistDao;

  private volatile ScanResultDao _scanResultDao;

  private volatile NotificationHistoryDao _notificationHistoryDao;

  private volatile UserPreferenceDao _userPreferenceDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(14) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `watchlist` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `symbol` TEXT NOT NULL, `companyName` TEXT NOT NULL, `groupName` TEXT NOT NULL, `instrumentKey` TEXT NOT NULL, `sourceType` TEXT NOT NULL, `isCustom` INTEGER NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_watchlist_symbol_groupName` ON `watchlist` (`symbol`, `groupName`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `scan_results` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `symbol` TEXT NOT NULL, `pattern` TEXT NOT NULL, `timeframe` TEXT NOT NULL, `detectedAtMillis` INTEGER NOT NULL, `currentPrice` REAL NOT NULL, `openPrice` REAL, `closePrice` REAL, `candleTimeMillis` INTEGER NOT NULL, `dedupeKey` TEXT NOT NULL, `companyName` TEXT, `isin` TEXT, `startDate` TEXT, `endDate` TEXT, `startClose` REAL, `endClose` REAL, `percentageChange` REAL, `direction` TEXT, `tradingDays` INTEGER, `fastEma` REAL, `slowEma` REAL, `volume` INTEGER, `avgVolume` REAL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_scan_results_dedupeKey` ON `scan_results` (`dedupeKey`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_scan_results_symbol` ON `scan_results` (`symbol`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `notification_history` (`dedupeKey` TEXT NOT NULL, `createdAtMillis` INTEGER NOT NULL, PRIMARY KEY(`dedupeKey`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `user_preferences` (`id` INTEGER NOT NULL, `hammerEnabled` INTEGER NOT NULL, `invertedHammerEnabled` INTEGER NOT NULL, `pinBarEnabled` INTEGER NOT NULL, `dojiEnabled` INTEGER NOT NULL, `shootingStarEnabled` INTEGER NOT NULL, `emaCrossoverEnabled` INTEGER NOT NULL, `fastEmaPeriod` INTEGER NOT NULL, `slowEmaPeriod` INTEGER NOT NULL, `macdCrossoverEnabled` INTEGER NOT NULL, `macdFastPeriod` INTEGER NOT NULL, `macdSlowPeriod` INTEGER NOT NULL, `macdSignalPeriod` INTEGER NOT NULL, `breakoutEnabled` INTEGER NOT NULL, `breakoutStartTime` TEXT NOT NULL, `breakoutEndTime` TEXT NOT NULL, `breakoutType` TEXT NOT NULL, `gapEnabled` INTEGER NOT NULL, `gapPercentage` REAL NOT NULL, `gapDirection` TEXT NOT NULL, `volumeSpikeEnabled` INTEGER NOT NULL, `volumeSpikeMultiplier` REAL NOT NULL, `volumeSpikePeriod` INTEGER NOT NULL, `redCandleEnabled` INTEGER NOT NULL, `timeframe` TEXT NOT NULL, `notificationsEnabled` INTEGER NOT NULL, `soundEnabled` INTEGER NOT NULL, `vibrationEnabled` INTEGER NOT NULL, `watchlistType` TEXT NOT NULL, `lastFirstFiveScanDate` TEXT, `lastScanTimeMillis` INTEGER, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cac37546a1058c4fb2055408655050cd')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `watchlist`");
        db.execSQL("DROP TABLE IF EXISTS `scan_results`");
        db.execSQL("DROP TABLE IF EXISTS `notification_history`");
        db.execSQL("DROP TABLE IF EXISTS `user_preferences`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsWatchlist = new HashMap<String, TableInfo.Column>(7);
        _columnsWatchlist.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlist.put("symbol", new TableInfo.Column("symbol", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlist.put("companyName", new TableInfo.Column("companyName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlist.put("groupName", new TableInfo.Column("groupName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlist.put("instrumentKey", new TableInfo.Column("instrumentKey", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlist.put("sourceType", new TableInfo.Column("sourceType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlist.put("isCustom", new TableInfo.Column("isCustom", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWatchlist = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWatchlist = new HashSet<TableInfo.Index>(1);
        _indicesWatchlist.add(new TableInfo.Index("index_watchlist_symbol_groupName", true, Arrays.asList("symbol", "groupName"), Arrays.asList("ASC", "ASC")));
        final TableInfo _infoWatchlist = new TableInfo("watchlist", _columnsWatchlist, _foreignKeysWatchlist, _indicesWatchlist);
        final TableInfo _existingWatchlist = TableInfo.read(db, "watchlist");
        if (!_infoWatchlist.equals(_existingWatchlist)) {
          return new RoomOpenHelper.ValidationResult(false, "watchlist(com.stockscanner.entity.WatchlistStockEntity).\n"
                  + " Expected:\n" + _infoWatchlist + "\n"
                  + " Found:\n" + _existingWatchlist);
        }
        final HashMap<String, TableInfo.Column> _columnsScanResults = new HashMap<String, TableInfo.Column>(23);
        _columnsScanResults.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("symbol", new TableInfo.Column("symbol", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("pattern", new TableInfo.Column("pattern", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("timeframe", new TableInfo.Column("timeframe", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("detectedAtMillis", new TableInfo.Column("detectedAtMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("currentPrice", new TableInfo.Column("currentPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("openPrice", new TableInfo.Column("openPrice", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("closePrice", new TableInfo.Column("closePrice", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("candleTimeMillis", new TableInfo.Column("candleTimeMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("dedupeKey", new TableInfo.Column("dedupeKey", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("companyName", new TableInfo.Column("companyName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("isin", new TableInfo.Column("isin", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("startDate", new TableInfo.Column("startDate", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("endDate", new TableInfo.Column("endDate", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("startClose", new TableInfo.Column("startClose", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("endClose", new TableInfo.Column("endClose", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("percentageChange", new TableInfo.Column("percentageChange", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("direction", new TableInfo.Column("direction", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("tradingDays", new TableInfo.Column("tradingDays", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("fastEma", new TableInfo.Column("fastEma", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("slowEma", new TableInfo.Column("slowEma", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("volume", new TableInfo.Column("volume", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("avgVolume", new TableInfo.Column("avgVolume", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysScanResults = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesScanResults = new HashSet<TableInfo.Index>(2);
        _indicesScanResults.add(new TableInfo.Index("index_scan_results_dedupeKey", true, Arrays.asList("dedupeKey"), Arrays.asList("ASC")));
        _indicesScanResults.add(new TableInfo.Index("index_scan_results_symbol", false, Arrays.asList("symbol"), Arrays.asList("ASC")));
        final TableInfo _infoScanResults = new TableInfo("scan_results", _columnsScanResults, _foreignKeysScanResults, _indicesScanResults);
        final TableInfo _existingScanResults = TableInfo.read(db, "scan_results");
        if (!_infoScanResults.equals(_existingScanResults)) {
          return new RoomOpenHelper.ValidationResult(false, "scan_results(com.stockscanner.entity.ScanResultEntity).\n"
                  + " Expected:\n" + _infoScanResults + "\n"
                  + " Found:\n" + _existingScanResults);
        }
        final HashMap<String, TableInfo.Column> _columnsNotificationHistory = new HashMap<String, TableInfo.Column>(2);
        _columnsNotificationHistory.put("dedupeKey", new TableInfo.Column("dedupeKey", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificationHistory.put("createdAtMillis", new TableInfo.Column("createdAtMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysNotificationHistory = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesNotificationHistory = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoNotificationHistory = new TableInfo("notification_history", _columnsNotificationHistory, _foreignKeysNotificationHistory, _indicesNotificationHistory);
        final TableInfo _existingNotificationHistory = TableInfo.read(db, "notification_history");
        if (!_infoNotificationHistory.equals(_existingNotificationHistory)) {
          return new RoomOpenHelper.ValidationResult(false, "notification_history(com.stockscanner.entity.NotificationHistoryEntity).\n"
                  + " Expected:\n" + _infoNotificationHistory + "\n"
                  + " Found:\n" + _existingNotificationHistory);
        }
        final HashMap<String, TableInfo.Column> _columnsUserPreferences = new HashMap<String, TableInfo.Column>(31);
        _columnsUserPreferences.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("hammerEnabled", new TableInfo.Column("hammerEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("invertedHammerEnabled", new TableInfo.Column("invertedHammerEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("pinBarEnabled", new TableInfo.Column("pinBarEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("dojiEnabled", new TableInfo.Column("dojiEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("shootingStarEnabled", new TableInfo.Column("shootingStarEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("emaCrossoverEnabled", new TableInfo.Column("emaCrossoverEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("fastEmaPeriod", new TableInfo.Column("fastEmaPeriod", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("slowEmaPeriod", new TableInfo.Column("slowEmaPeriod", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("macdCrossoverEnabled", new TableInfo.Column("macdCrossoverEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("macdFastPeriod", new TableInfo.Column("macdFastPeriod", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("macdSlowPeriod", new TableInfo.Column("macdSlowPeriod", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("macdSignalPeriod", new TableInfo.Column("macdSignalPeriod", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("breakoutEnabled", new TableInfo.Column("breakoutEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("breakoutStartTime", new TableInfo.Column("breakoutStartTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("breakoutEndTime", new TableInfo.Column("breakoutEndTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("breakoutType", new TableInfo.Column("breakoutType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("gapEnabled", new TableInfo.Column("gapEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("gapPercentage", new TableInfo.Column("gapPercentage", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("gapDirection", new TableInfo.Column("gapDirection", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("volumeSpikeEnabled", new TableInfo.Column("volumeSpikeEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("volumeSpikeMultiplier", new TableInfo.Column("volumeSpikeMultiplier", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("volumeSpikePeriod", new TableInfo.Column("volumeSpikePeriod", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("redCandleEnabled", new TableInfo.Column("redCandleEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("timeframe", new TableInfo.Column("timeframe", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("notificationsEnabled", new TableInfo.Column("notificationsEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("soundEnabled", new TableInfo.Column("soundEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("vibrationEnabled", new TableInfo.Column("vibrationEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("watchlistType", new TableInfo.Column("watchlistType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("lastFirstFiveScanDate", new TableInfo.Column("lastFirstFiveScanDate", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserPreferences.put("lastScanTimeMillis", new TableInfo.Column("lastScanTimeMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserPreferences = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserPreferences = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserPreferences = new TableInfo("user_preferences", _columnsUserPreferences, _foreignKeysUserPreferences, _indicesUserPreferences);
        final TableInfo _existingUserPreferences = TableInfo.read(db, "user_preferences");
        if (!_infoUserPreferences.equals(_existingUserPreferences)) {
          return new RoomOpenHelper.ValidationResult(false, "user_preferences(com.stockscanner.entity.UserPreferenceEntity).\n"
                  + " Expected:\n" + _infoUserPreferences + "\n"
                  + " Found:\n" + _existingUserPreferences);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "cac37546a1058c4fb2055408655050cd", "e6a7d9c4be895ab89cb20f946b824a00");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "watchlist","scan_results","notification_history","user_preferences");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `watchlist`");
      _db.execSQL("DELETE FROM `scan_results`");
      _db.execSQL("DELETE FROM `notification_history`");
      _db.execSQL("DELETE FROM `user_preferences`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(WatchlistDao.class, WatchlistDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ScanResultDao.class, ScanResultDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NotificationHistoryDao.class, NotificationHistoryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(UserPreferenceDao.class, UserPreferenceDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public WatchlistDao watchlistDao() {
    if (_watchlistDao != null) {
      return _watchlistDao;
    } else {
      synchronized(this) {
        if(_watchlistDao == null) {
          _watchlistDao = new WatchlistDao_Impl(this);
        }
        return _watchlistDao;
      }
    }
  }

  @Override
  public ScanResultDao scanResultDao() {
    if (_scanResultDao != null) {
      return _scanResultDao;
    } else {
      synchronized(this) {
        if(_scanResultDao == null) {
          _scanResultDao = new ScanResultDao_Impl(this);
        }
        return _scanResultDao;
      }
    }
  }

  @Override
  public NotificationHistoryDao notificationHistoryDao() {
    if (_notificationHistoryDao != null) {
      return _notificationHistoryDao;
    } else {
      synchronized(this) {
        if(_notificationHistoryDao == null) {
          _notificationHistoryDao = new NotificationHistoryDao_Impl(this);
        }
        return _notificationHistoryDao;
      }
    }
  }

  @Override
  public UserPreferenceDao userPreferenceDao() {
    if (_userPreferenceDao != null) {
      return _userPreferenceDao;
    } else {
      synchronized(this) {
        if(_userPreferenceDao == null) {
          _userPreferenceDao = new UserPreferenceDao_Impl(this);
        }
        return _userPreferenceDao;
      }
    }
  }
}
