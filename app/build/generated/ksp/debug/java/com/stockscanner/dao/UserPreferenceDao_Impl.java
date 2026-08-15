package com.stockscanner.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.stockscanner.entity.UserPreferenceEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UserPreferenceDao_Impl implements UserPreferenceDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserPreferenceEntity> __insertionAdapterOfUserPreferenceEntity;

  private final EntityDeletionOrUpdateAdapter<UserPreferenceEntity> __updateAdapterOfUserPreferenceEntity;

  public UserPreferenceDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserPreferenceEntity = new EntityInsertionAdapter<UserPreferenceEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `user_preferences` (`id`,`hammerEnabled`,`invertedHammerEnabled`,`pinBarEnabled`,`dojiEnabled`,`shootingStarEnabled`,`emaCrossoverEnabled`,`fastEmaPeriod`,`slowEmaPeriod`,`macdCrossoverEnabled`,`macdFastPeriod`,`macdSlowPeriod`,`macdSignalPeriod`,`breakoutEnabled`,`breakoutStartTime`,`breakoutEndTime`,`breakoutType`,`gapEnabled`,`gapPercentage`,`gapDirection`,`volumeSpikeEnabled`,`volumeSpikeMultiplier`,`volumeSpikePeriod`,`redCandleEnabled`,`timeframe`,`notificationsEnabled`,`soundEnabled`,`vibrationEnabled`,`watchlistType`,`lastFirstFiveScanDate`,`lastScanTimeMillis`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserPreferenceEntity entity) {
        statement.bindLong(1, entity.getId());
        final int _tmp = entity.getHammerEnabled() ? 1 : 0;
        statement.bindLong(2, _tmp);
        final int _tmp_1 = entity.getInvertedHammerEnabled() ? 1 : 0;
        statement.bindLong(3, _tmp_1);
        final int _tmp_2 = entity.getPinBarEnabled() ? 1 : 0;
        statement.bindLong(4, _tmp_2);
        final int _tmp_3 = entity.getDojiEnabled() ? 1 : 0;
        statement.bindLong(5, _tmp_3);
        final int _tmp_4 = entity.getShootingStarEnabled() ? 1 : 0;
        statement.bindLong(6, _tmp_4);
        final int _tmp_5 = entity.getEmaCrossoverEnabled() ? 1 : 0;
        statement.bindLong(7, _tmp_5);
        statement.bindLong(8, entity.getFastEmaPeriod());
        statement.bindLong(9, entity.getSlowEmaPeriod());
        final int _tmp_6 = entity.getMacdCrossoverEnabled() ? 1 : 0;
        statement.bindLong(10, _tmp_6);
        statement.bindLong(11, entity.getMacdFastPeriod());
        statement.bindLong(12, entity.getMacdSlowPeriod());
        statement.bindLong(13, entity.getMacdSignalPeriod());
        final int _tmp_7 = entity.getBreakoutEnabled() ? 1 : 0;
        statement.bindLong(14, _tmp_7);
        statement.bindString(15, entity.getBreakoutStartTime());
        statement.bindString(16, entity.getBreakoutEndTime());
        statement.bindString(17, entity.getBreakoutType());
        final int _tmp_8 = entity.getGapEnabled() ? 1 : 0;
        statement.bindLong(18, _tmp_8);
        statement.bindDouble(19, entity.getGapPercentage());
        statement.bindString(20, entity.getGapDirection());
        final int _tmp_9 = entity.getVolumeSpikeEnabled() ? 1 : 0;
        statement.bindLong(21, _tmp_9);
        statement.bindDouble(22, entity.getVolumeSpikeMultiplier());
        statement.bindLong(23, entity.getVolumeSpikePeriod());
        final int _tmp_10 = entity.getRedCandleEnabled() ? 1 : 0;
        statement.bindLong(24, _tmp_10);
        statement.bindString(25, entity.getTimeframe());
        final int _tmp_11 = entity.getNotificationsEnabled() ? 1 : 0;
        statement.bindLong(26, _tmp_11);
        final int _tmp_12 = entity.getSoundEnabled() ? 1 : 0;
        statement.bindLong(27, _tmp_12);
        final int _tmp_13 = entity.getVibrationEnabled() ? 1 : 0;
        statement.bindLong(28, _tmp_13);
        statement.bindString(29, entity.getWatchlistType());
        if (entity.getLastFirstFiveScanDate() == null) {
          statement.bindNull(30);
        } else {
          statement.bindString(30, entity.getLastFirstFiveScanDate());
        }
        if (entity.getLastScanTimeMillis() == null) {
          statement.bindNull(31);
        } else {
          statement.bindLong(31, entity.getLastScanTimeMillis());
        }
      }
    };
    this.__updateAdapterOfUserPreferenceEntity = new EntityDeletionOrUpdateAdapter<UserPreferenceEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `user_preferences` SET `id` = ?,`hammerEnabled` = ?,`invertedHammerEnabled` = ?,`pinBarEnabled` = ?,`dojiEnabled` = ?,`shootingStarEnabled` = ?,`emaCrossoverEnabled` = ?,`fastEmaPeriod` = ?,`slowEmaPeriod` = ?,`macdCrossoverEnabled` = ?,`macdFastPeriod` = ?,`macdSlowPeriod` = ?,`macdSignalPeriod` = ?,`breakoutEnabled` = ?,`breakoutStartTime` = ?,`breakoutEndTime` = ?,`breakoutType` = ?,`gapEnabled` = ?,`gapPercentage` = ?,`gapDirection` = ?,`volumeSpikeEnabled` = ?,`volumeSpikeMultiplier` = ?,`volumeSpikePeriod` = ?,`redCandleEnabled` = ?,`timeframe` = ?,`notificationsEnabled` = ?,`soundEnabled` = ?,`vibrationEnabled` = ?,`watchlistType` = ?,`lastFirstFiveScanDate` = ?,`lastScanTimeMillis` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserPreferenceEntity entity) {
        statement.bindLong(1, entity.getId());
        final int _tmp = entity.getHammerEnabled() ? 1 : 0;
        statement.bindLong(2, _tmp);
        final int _tmp_1 = entity.getInvertedHammerEnabled() ? 1 : 0;
        statement.bindLong(3, _tmp_1);
        final int _tmp_2 = entity.getPinBarEnabled() ? 1 : 0;
        statement.bindLong(4, _tmp_2);
        final int _tmp_3 = entity.getDojiEnabled() ? 1 : 0;
        statement.bindLong(5, _tmp_3);
        final int _tmp_4 = entity.getShootingStarEnabled() ? 1 : 0;
        statement.bindLong(6, _tmp_4);
        final int _tmp_5 = entity.getEmaCrossoverEnabled() ? 1 : 0;
        statement.bindLong(7, _tmp_5);
        statement.bindLong(8, entity.getFastEmaPeriod());
        statement.bindLong(9, entity.getSlowEmaPeriod());
        final int _tmp_6 = entity.getMacdCrossoverEnabled() ? 1 : 0;
        statement.bindLong(10, _tmp_6);
        statement.bindLong(11, entity.getMacdFastPeriod());
        statement.bindLong(12, entity.getMacdSlowPeriod());
        statement.bindLong(13, entity.getMacdSignalPeriod());
        final int _tmp_7 = entity.getBreakoutEnabled() ? 1 : 0;
        statement.bindLong(14, _tmp_7);
        statement.bindString(15, entity.getBreakoutStartTime());
        statement.bindString(16, entity.getBreakoutEndTime());
        statement.bindString(17, entity.getBreakoutType());
        final int _tmp_8 = entity.getGapEnabled() ? 1 : 0;
        statement.bindLong(18, _tmp_8);
        statement.bindDouble(19, entity.getGapPercentage());
        statement.bindString(20, entity.getGapDirection());
        final int _tmp_9 = entity.getVolumeSpikeEnabled() ? 1 : 0;
        statement.bindLong(21, _tmp_9);
        statement.bindDouble(22, entity.getVolumeSpikeMultiplier());
        statement.bindLong(23, entity.getVolumeSpikePeriod());
        final int _tmp_10 = entity.getRedCandleEnabled() ? 1 : 0;
        statement.bindLong(24, _tmp_10);
        statement.bindString(25, entity.getTimeframe());
        final int _tmp_11 = entity.getNotificationsEnabled() ? 1 : 0;
        statement.bindLong(26, _tmp_11);
        final int _tmp_12 = entity.getSoundEnabled() ? 1 : 0;
        statement.bindLong(27, _tmp_12);
        final int _tmp_13 = entity.getVibrationEnabled() ? 1 : 0;
        statement.bindLong(28, _tmp_13);
        statement.bindString(29, entity.getWatchlistType());
        if (entity.getLastFirstFiveScanDate() == null) {
          statement.bindNull(30);
        } else {
          statement.bindString(30, entity.getLastFirstFiveScanDate());
        }
        if (entity.getLastScanTimeMillis() == null) {
          statement.bindNull(31);
        } else {
          statement.bindLong(31, entity.getLastScanTimeMillis());
        }
        statement.bindLong(32, entity.getId());
      }
    };
  }

  @Override
  public Object upsert(final UserPreferenceEntity preferences,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserPreferenceEntity.insert(preferences);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final UserPreferenceEntity preferences,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfUserPreferenceEntity.handle(preferences);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<UserPreferenceEntity> observe() {
    final String _sql = "SELECT * FROM user_preferences WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"user_preferences"}, new Callable<UserPreferenceEntity>() {
      @Override
      @Nullable
      public UserPreferenceEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfHammerEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "hammerEnabled");
          final int _cursorIndexOfInvertedHammerEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "invertedHammerEnabled");
          final int _cursorIndexOfPinBarEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pinBarEnabled");
          final int _cursorIndexOfDojiEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "dojiEnabled");
          final int _cursorIndexOfShootingStarEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "shootingStarEnabled");
          final int _cursorIndexOfEmaCrossoverEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emaCrossoverEnabled");
          final int _cursorIndexOfFastEmaPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "fastEmaPeriod");
          final int _cursorIndexOfSlowEmaPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "slowEmaPeriod");
          final int _cursorIndexOfMacdCrossoverEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "macdCrossoverEnabled");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfBreakoutEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "breakoutEnabled");
          final int _cursorIndexOfBreakoutStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "breakoutStartTime");
          final int _cursorIndexOfBreakoutEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "breakoutEndTime");
          final int _cursorIndexOfBreakoutType = CursorUtil.getColumnIndexOrThrow(_cursor, "breakoutType");
          final int _cursorIndexOfGapEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "gapEnabled");
          final int _cursorIndexOfGapPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "gapPercentage");
          final int _cursorIndexOfGapDirection = CursorUtil.getColumnIndexOrThrow(_cursor, "gapDirection");
          final int _cursorIndexOfVolumeSpikeEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "volumeSpikeEnabled");
          final int _cursorIndexOfVolumeSpikeMultiplier = CursorUtil.getColumnIndexOrThrow(_cursor, "volumeSpikeMultiplier");
          final int _cursorIndexOfVolumeSpikePeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "volumeSpikePeriod");
          final int _cursorIndexOfRedCandleEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "redCandleEnabled");
          final int _cursorIndexOfTimeframe = CursorUtil.getColumnIndexOrThrow(_cursor, "timeframe");
          final int _cursorIndexOfNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationsEnabled");
          final int _cursorIndexOfSoundEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "soundEnabled");
          final int _cursorIndexOfVibrationEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "vibrationEnabled");
          final int _cursorIndexOfWatchlistType = CursorUtil.getColumnIndexOrThrow(_cursor, "watchlistType");
          final int _cursorIndexOfLastFirstFiveScanDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFirstFiveScanDate");
          final int _cursorIndexOfLastScanTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "lastScanTimeMillis");
          final UserPreferenceEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final boolean _tmpHammerEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHammerEnabled);
            _tmpHammerEnabled = _tmp != 0;
            final boolean _tmpInvertedHammerEnabled;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfInvertedHammerEnabled);
            _tmpInvertedHammerEnabled = _tmp_1 != 0;
            final boolean _tmpPinBarEnabled;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfPinBarEnabled);
            _tmpPinBarEnabled = _tmp_2 != 0;
            final boolean _tmpDojiEnabled;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfDojiEnabled);
            _tmpDojiEnabled = _tmp_3 != 0;
            final boolean _tmpShootingStarEnabled;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfShootingStarEnabled);
            _tmpShootingStarEnabled = _tmp_4 != 0;
            final boolean _tmpEmaCrossoverEnabled;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfEmaCrossoverEnabled);
            _tmpEmaCrossoverEnabled = _tmp_5 != 0;
            final int _tmpFastEmaPeriod;
            _tmpFastEmaPeriod = _cursor.getInt(_cursorIndexOfFastEmaPeriod);
            final int _tmpSlowEmaPeriod;
            _tmpSlowEmaPeriod = _cursor.getInt(_cursorIndexOfSlowEmaPeriod);
            final boolean _tmpMacdCrossoverEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfMacdCrossoverEnabled);
            _tmpMacdCrossoverEnabled = _tmp_6 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpBreakoutEnabled;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfBreakoutEnabled);
            _tmpBreakoutEnabled = _tmp_7 != 0;
            final String _tmpBreakoutStartTime;
            _tmpBreakoutStartTime = _cursor.getString(_cursorIndexOfBreakoutStartTime);
            final String _tmpBreakoutEndTime;
            _tmpBreakoutEndTime = _cursor.getString(_cursorIndexOfBreakoutEndTime);
            final String _tmpBreakoutType;
            _tmpBreakoutType = _cursor.getString(_cursorIndexOfBreakoutType);
            final boolean _tmpGapEnabled;
            final int _tmp_8;
            _tmp_8 = _cursor.getInt(_cursorIndexOfGapEnabled);
            _tmpGapEnabled = _tmp_8 != 0;
            final double _tmpGapPercentage;
            _tmpGapPercentage = _cursor.getDouble(_cursorIndexOfGapPercentage);
            final String _tmpGapDirection;
            _tmpGapDirection = _cursor.getString(_cursorIndexOfGapDirection);
            final boolean _tmpVolumeSpikeEnabled;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfVolumeSpikeEnabled);
            _tmpVolumeSpikeEnabled = _tmp_9 != 0;
            final double _tmpVolumeSpikeMultiplier;
            _tmpVolumeSpikeMultiplier = _cursor.getDouble(_cursorIndexOfVolumeSpikeMultiplier);
            final int _tmpVolumeSpikePeriod;
            _tmpVolumeSpikePeriod = _cursor.getInt(_cursorIndexOfVolumeSpikePeriod);
            final boolean _tmpRedCandleEnabled;
            final int _tmp_10;
            _tmp_10 = _cursor.getInt(_cursorIndexOfRedCandleEnabled);
            _tmpRedCandleEnabled = _tmp_10 != 0;
            final String _tmpTimeframe;
            _tmpTimeframe = _cursor.getString(_cursorIndexOfTimeframe);
            final boolean _tmpNotificationsEnabled;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfNotificationsEnabled);
            _tmpNotificationsEnabled = _tmp_11 != 0;
            final boolean _tmpSoundEnabled;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfSoundEnabled);
            _tmpSoundEnabled = _tmp_12 != 0;
            final boolean _tmpVibrationEnabled;
            final int _tmp_13;
            _tmp_13 = _cursor.getInt(_cursorIndexOfVibrationEnabled);
            _tmpVibrationEnabled = _tmp_13 != 0;
            final String _tmpWatchlistType;
            _tmpWatchlistType = _cursor.getString(_cursorIndexOfWatchlistType);
            final String _tmpLastFirstFiveScanDate;
            if (_cursor.isNull(_cursorIndexOfLastFirstFiveScanDate)) {
              _tmpLastFirstFiveScanDate = null;
            } else {
              _tmpLastFirstFiveScanDate = _cursor.getString(_cursorIndexOfLastFirstFiveScanDate);
            }
            final Long _tmpLastScanTimeMillis;
            if (_cursor.isNull(_cursorIndexOfLastScanTimeMillis)) {
              _tmpLastScanTimeMillis = null;
            } else {
              _tmpLastScanTimeMillis = _cursor.getLong(_cursorIndexOfLastScanTimeMillis);
            }
            _result = new UserPreferenceEntity(_tmpId,_tmpHammerEnabled,_tmpInvertedHammerEnabled,_tmpPinBarEnabled,_tmpDojiEnabled,_tmpShootingStarEnabled,_tmpEmaCrossoverEnabled,_tmpFastEmaPeriod,_tmpSlowEmaPeriod,_tmpMacdCrossoverEnabled,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpBreakoutEnabled,_tmpBreakoutStartTime,_tmpBreakoutEndTime,_tmpBreakoutType,_tmpGapEnabled,_tmpGapPercentage,_tmpGapDirection,_tmpVolumeSpikeEnabled,_tmpVolumeSpikeMultiplier,_tmpVolumeSpikePeriod,_tmpRedCandleEnabled,_tmpTimeframe,_tmpNotificationsEnabled,_tmpSoundEnabled,_tmpVibrationEnabled,_tmpWatchlistType,_tmpLastFirstFiveScanDate,_tmpLastScanTimeMillis);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object get(final Continuation<? super UserPreferenceEntity> $completion) {
    final String _sql = "SELECT * FROM user_preferences WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserPreferenceEntity>() {
      @Override
      @Nullable
      public UserPreferenceEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfHammerEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "hammerEnabled");
          final int _cursorIndexOfInvertedHammerEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "invertedHammerEnabled");
          final int _cursorIndexOfPinBarEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pinBarEnabled");
          final int _cursorIndexOfDojiEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "dojiEnabled");
          final int _cursorIndexOfShootingStarEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "shootingStarEnabled");
          final int _cursorIndexOfEmaCrossoverEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emaCrossoverEnabled");
          final int _cursorIndexOfFastEmaPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "fastEmaPeriod");
          final int _cursorIndexOfSlowEmaPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "slowEmaPeriod");
          final int _cursorIndexOfMacdCrossoverEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "macdCrossoverEnabled");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfBreakoutEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "breakoutEnabled");
          final int _cursorIndexOfBreakoutStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "breakoutStartTime");
          final int _cursorIndexOfBreakoutEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "breakoutEndTime");
          final int _cursorIndexOfBreakoutType = CursorUtil.getColumnIndexOrThrow(_cursor, "breakoutType");
          final int _cursorIndexOfGapEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "gapEnabled");
          final int _cursorIndexOfGapPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "gapPercentage");
          final int _cursorIndexOfGapDirection = CursorUtil.getColumnIndexOrThrow(_cursor, "gapDirection");
          final int _cursorIndexOfVolumeSpikeEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "volumeSpikeEnabled");
          final int _cursorIndexOfVolumeSpikeMultiplier = CursorUtil.getColumnIndexOrThrow(_cursor, "volumeSpikeMultiplier");
          final int _cursorIndexOfVolumeSpikePeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "volumeSpikePeriod");
          final int _cursorIndexOfRedCandleEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "redCandleEnabled");
          final int _cursorIndexOfTimeframe = CursorUtil.getColumnIndexOrThrow(_cursor, "timeframe");
          final int _cursorIndexOfNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "notificationsEnabled");
          final int _cursorIndexOfSoundEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "soundEnabled");
          final int _cursorIndexOfVibrationEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "vibrationEnabled");
          final int _cursorIndexOfWatchlistType = CursorUtil.getColumnIndexOrThrow(_cursor, "watchlistType");
          final int _cursorIndexOfLastFirstFiveScanDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFirstFiveScanDate");
          final int _cursorIndexOfLastScanTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "lastScanTimeMillis");
          final UserPreferenceEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final boolean _tmpHammerEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHammerEnabled);
            _tmpHammerEnabled = _tmp != 0;
            final boolean _tmpInvertedHammerEnabled;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfInvertedHammerEnabled);
            _tmpInvertedHammerEnabled = _tmp_1 != 0;
            final boolean _tmpPinBarEnabled;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfPinBarEnabled);
            _tmpPinBarEnabled = _tmp_2 != 0;
            final boolean _tmpDojiEnabled;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfDojiEnabled);
            _tmpDojiEnabled = _tmp_3 != 0;
            final boolean _tmpShootingStarEnabled;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfShootingStarEnabled);
            _tmpShootingStarEnabled = _tmp_4 != 0;
            final boolean _tmpEmaCrossoverEnabled;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfEmaCrossoverEnabled);
            _tmpEmaCrossoverEnabled = _tmp_5 != 0;
            final int _tmpFastEmaPeriod;
            _tmpFastEmaPeriod = _cursor.getInt(_cursorIndexOfFastEmaPeriod);
            final int _tmpSlowEmaPeriod;
            _tmpSlowEmaPeriod = _cursor.getInt(_cursorIndexOfSlowEmaPeriod);
            final boolean _tmpMacdCrossoverEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfMacdCrossoverEnabled);
            _tmpMacdCrossoverEnabled = _tmp_6 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpBreakoutEnabled;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfBreakoutEnabled);
            _tmpBreakoutEnabled = _tmp_7 != 0;
            final String _tmpBreakoutStartTime;
            _tmpBreakoutStartTime = _cursor.getString(_cursorIndexOfBreakoutStartTime);
            final String _tmpBreakoutEndTime;
            _tmpBreakoutEndTime = _cursor.getString(_cursorIndexOfBreakoutEndTime);
            final String _tmpBreakoutType;
            _tmpBreakoutType = _cursor.getString(_cursorIndexOfBreakoutType);
            final boolean _tmpGapEnabled;
            final int _tmp_8;
            _tmp_8 = _cursor.getInt(_cursorIndexOfGapEnabled);
            _tmpGapEnabled = _tmp_8 != 0;
            final double _tmpGapPercentage;
            _tmpGapPercentage = _cursor.getDouble(_cursorIndexOfGapPercentage);
            final String _tmpGapDirection;
            _tmpGapDirection = _cursor.getString(_cursorIndexOfGapDirection);
            final boolean _tmpVolumeSpikeEnabled;
            final int _tmp_9;
            _tmp_9 = _cursor.getInt(_cursorIndexOfVolumeSpikeEnabled);
            _tmpVolumeSpikeEnabled = _tmp_9 != 0;
            final double _tmpVolumeSpikeMultiplier;
            _tmpVolumeSpikeMultiplier = _cursor.getDouble(_cursorIndexOfVolumeSpikeMultiplier);
            final int _tmpVolumeSpikePeriod;
            _tmpVolumeSpikePeriod = _cursor.getInt(_cursorIndexOfVolumeSpikePeriod);
            final boolean _tmpRedCandleEnabled;
            final int _tmp_10;
            _tmp_10 = _cursor.getInt(_cursorIndexOfRedCandleEnabled);
            _tmpRedCandleEnabled = _tmp_10 != 0;
            final String _tmpTimeframe;
            _tmpTimeframe = _cursor.getString(_cursorIndexOfTimeframe);
            final boolean _tmpNotificationsEnabled;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfNotificationsEnabled);
            _tmpNotificationsEnabled = _tmp_11 != 0;
            final boolean _tmpSoundEnabled;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfSoundEnabled);
            _tmpSoundEnabled = _tmp_12 != 0;
            final boolean _tmpVibrationEnabled;
            final int _tmp_13;
            _tmp_13 = _cursor.getInt(_cursorIndexOfVibrationEnabled);
            _tmpVibrationEnabled = _tmp_13 != 0;
            final String _tmpWatchlistType;
            _tmpWatchlistType = _cursor.getString(_cursorIndexOfWatchlistType);
            final String _tmpLastFirstFiveScanDate;
            if (_cursor.isNull(_cursorIndexOfLastFirstFiveScanDate)) {
              _tmpLastFirstFiveScanDate = null;
            } else {
              _tmpLastFirstFiveScanDate = _cursor.getString(_cursorIndexOfLastFirstFiveScanDate);
            }
            final Long _tmpLastScanTimeMillis;
            if (_cursor.isNull(_cursorIndexOfLastScanTimeMillis)) {
              _tmpLastScanTimeMillis = null;
            } else {
              _tmpLastScanTimeMillis = _cursor.getLong(_cursorIndexOfLastScanTimeMillis);
            }
            _result = new UserPreferenceEntity(_tmpId,_tmpHammerEnabled,_tmpInvertedHammerEnabled,_tmpPinBarEnabled,_tmpDojiEnabled,_tmpShootingStarEnabled,_tmpEmaCrossoverEnabled,_tmpFastEmaPeriod,_tmpSlowEmaPeriod,_tmpMacdCrossoverEnabled,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpBreakoutEnabled,_tmpBreakoutStartTime,_tmpBreakoutEndTime,_tmpBreakoutType,_tmpGapEnabled,_tmpGapPercentage,_tmpGapDirection,_tmpVolumeSpikeEnabled,_tmpVolumeSpikeMultiplier,_tmpVolumeSpikePeriod,_tmpRedCandleEnabled,_tmpTimeframe,_tmpNotificationsEnabled,_tmpSoundEnabled,_tmpVibrationEnabled,_tmpWatchlistType,_tmpLastFirstFiveScanDate,_tmpLastScanTimeMillis);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
