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
        return "INSERT OR REPLACE INTO `user_preferences` (`id`,`hammerEnabled`,`invertedHammerEnabled`,`pinBarEnabled`,`dojiEnabled`,`redCandleEnabled`,`timeframe`,`notificationsEnabled`,`soundEnabled`,`vibrationEnabled`,`watchlistType`,`lastFirstFiveScanDate`,`lastScanTimeMillis`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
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
        final int _tmp_4 = entity.getRedCandleEnabled() ? 1 : 0;
        statement.bindLong(6, _tmp_4);
        statement.bindString(7, entity.getTimeframe());
        final int _tmp_5 = entity.getNotificationsEnabled() ? 1 : 0;
        statement.bindLong(8, _tmp_5);
        final int _tmp_6 = entity.getSoundEnabled() ? 1 : 0;
        statement.bindLong(9, _tmp_6);
        final int _tmp_7 = entity.getVibrationEnabled() ? 1 : 0;
        statement.bindLong(10, _tmp_7);
        statement.bindString(11, entity.getWatchlistType());
        if (entity.getLastFirstFiveScanDate() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getLastFirstFiveScanDate());
        }
        if (entity.getLastScanTimeMillis() == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, entity.getLastScanTimeMillis());
        }
      }
    };
    this.__updateAdapterOfUserPreferenceEntity = new EntityDeletionOrUpdateAdapter<UserPreferenceEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `user_preferences` SET `id` = ?,`hammerEnabled` = ?,`invertedHammerEnabled` = ?,`pinBarEnabled` = ?,`dojiEnabled` = ?,`redCandleEnabled` = ?,`timeframe` = ?,`notificationsEnabled` = ?,`soundEnabled` = ?,`vibrationEnabled` = ?,`watchlistType` = ?,`lastFirstFiveScanDate` = ?,`lastScanTimeMillis` = ? WHERE `id` = ?";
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
        final int _tmp_4 = entity.getRedCandleEnabled() ? 1 : 0;
        statement.bindLong(6, _tmp_4);
        statement.bindString(7, entity.getTimeframe());
        final int _tmp_5 = entity.getNotificationsEnabled() ? 1 : 0;
        statement.bindLong(8, _tmp_5);
        final int _tmp_6 = entity.getSoundEnabled() ? 1 : 0;
        statement.bindLong(9, _tmp_6);
        final int _tmp_7 = entity.getVibrationEnabled() ? 1 : 0;
        statement.bindLong(10, _tmp_7);
        statement.bindString(11, entity.getWatchlistType());
        if (entity.getLastFirstFiveScanDate() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getLastFirstFiveScanDate());
        }
        if (entity.getLastScanTimeMillis() == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, entity.getLastScanTimeMillis());
        }
        statement.bindLong(14, entity.getId());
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
            final boolean _tmpRedCandleEnabled;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfRedCandleEnabled);
            _tmpRedCandleEnabled = _tmp_4 != 0;
            final String _tmpTimeframe;
            _tmpTimeframe = _cursor.getString(_cursorIndexOfTimeframe);
            final boolean _tmpNotificationsEnabled;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfNotificationsEnabled);
            _tmpNotificationsEnabled = _tmp_5 != 0;
            final boolean _tmpSoundEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfSoundEnabled);
            _tmpSoundEnabled = _tmp_6 != 0;
            final boolean _tmpVibrationEnabled;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfVibrationEnabled);
            _tmpVibrationEnabled = _tmp_7 != 0;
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
            _result = new UserPreferenceEntity(_tmpId,_tmpHammerEnabled,_tmpInvertedHammerEnabled,_tmpPinBarEnabled,_tmpDojiEnabled,_tmpRedCandleEnabled,_tmpTimeframe,_tmpNotificationsEnabled,_tmpSoundEnabled,_tmpVibrationEnabled,_tmpWatchlistType,_tmpLastFirstFiveScanDate,_tmpLastScanTimeMillis);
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
            final boolean _tmpRedCandleEnabled;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfRedCandleEnabled);
            _tmpRedCandleEnabled = _tmp_4 != 0;
            final String _tmpTimeframe;
            _tmpTimeframe = _cursor.getString(_cursorIndexOfTimeframe);
            final boolean _tmpNotificationsEnabled;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfNotificationsEnabled);
            _tmpNotificationsEnabled = _tmp_5 != 0;
            final boolean _tmpSoundEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfSoundEnabled);
            _tmpSoundEnabled = _tmp_6 != 0;
            final boolean _tmpVibrationEnabled;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfVibrationEnabled);
            _tmpVibrationEnabled = _tmp_7 != 0;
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
            _result = new UserPreferenceEntity(_tmpId,_tmpHammerEnabled,_tmpInvertedHammerEnabled,_tmpPinBarEnabled,_tmpDojiEnabled,_tmpRedCandleEnabled,_tmpTimeframe,_tmpNotificationsEnabled,_tmpSoundEnabled,_tmpVibrationEnabled,_tmpWatchlistType,_tmpLastFirstFiveScanDate,_tmpLastScanTimeMillis);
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
