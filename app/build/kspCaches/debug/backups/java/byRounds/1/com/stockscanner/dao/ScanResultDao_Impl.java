package com.stockscanner.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.stockscanner.entity.ScanResultEntity;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ScanResultDao_Impl implements ScanResultDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ScanResultEntity> __insertionAdapterOfScanResultEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public ScanResultDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfScanResultEntity = new EntityInsertionAdapter<ScanResultEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `scan_results` (`id`,`symbol`,`pattern`,`timeframe`,`detectedAtMillis`,`currentPrice`,`openPrice`,`closePrice`,`candleTimeMillis`,`dedupeKey`,`companyName`,`isin`,`startDate`,`endDate`,`startClose`,`endClose`,`percentageChange`,`direction`,`tradingDays`,`fastEma`,`slowEma`,`volume`,`avgVolume`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScanResultEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getSymbol());
        statement.bindString(3, entity.getPattern());
        statement.bindString(4, entity.getTimeframe());
        statement.bindLong(5, entity.getDetectedAtMillis());
        statement.bindDouble(6, entity.getCurrentPrice());
        if (entity.getOpenPrice() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getOpenPrice());
        }
        if (entity.getClosePrice() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getClosePrice());
        }
        statement.bindLong(9, entity.getCandleTimeMillis());
        statement.bindString(10, entity.getDedupeKey());
        if (entity.getCompanyName() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getCompanyName());
        }
        if (entity.getIsin() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getIsin());
        }
        if (entity.getStartDate() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getStartDate());
        }
        if (entity.getEndDate() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getEndDate());
        }
        if (entity.getStartClose() == null) {
          statement.bindNull(15);
        } else {
          statement.bindDouble(15, entity.getStartClose());
        }
        if (entity.getEndClose() == null) {
          statement.bindNull(16);
        } else {
          statement.bindDouble(16, entity.getEndClose());
        }
        if (entity.getPercentageChange() == null) {
          statement.bindNull(17);
        } else {
          statement.bindDouble(17, entity.getPercentageChange());
        }
        if (entity.getDirection() == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.getDirection());
        }
        if (entity.getTradingDays() == null) {
          statement.bindNull(19);
        } else {
          statement.bindLong(19, entity.getTradingDays());
        }
        if (entity.getFastEma() == null) {
          statement.bindNull(20);
        } else {
          statement.bindDouble(20, entity.getFastEma());
        }
        if (entity.getSlowEma() == null) {
          statement.bindNull(21);
        } else {
          statement.bindDouble(21, entity.getSlowEma());
        }
        if (entity.getVolume() == null) {
          statement.bindNull(22);
        } else {
          statement.bindLong(22, entity.getVolume());
        }
        if (entity.getAvgVolume() == null) {
          statement.bindNull(23);
        } else {
          statement.bindDouble(23, entity.getAvgVolume());
        }
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM scan_results";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<ScanResultEntity> items,
      final Continuation<? super List<Long>> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<List<Long>>() {
      @Override
      @NonNull
      public List<Long> call() throws Exception {
        __db.beginTransaction();
        try {
          final List<Long> _result = __insertionAdapterOfScanResultEntity.insertAndReturnIdsList(items);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ScanResultEntity>> observeAll() {
    final String _sql = "SELECT * FROM scan_results ORDER BY detectedAtMillis DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"scan_results"}, new Callable<List<ScanResultEntity>>() {
      @Override
      @NonNull
      public List<ScanResultEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfPattern = CursorUtil.getColumnIndexOrThrow(_cursor, "pattern");
          final int _cursorIndexOfTimeframe = CursorUtil.getColumnIndexOrThrow(_cursor, "timeframe");
          final int _cursorIndexOfDetectedAtMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "detectedAtMillis");
          final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
          final int _cursorIndexOfOpenPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "openPrice");
          final int _cursorIndexOfClosePrice = CursorUtil.getColumnIndexOrThrow(_cursor, "closePrice");
          final int _cursorIndexOfCandleTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "candleTimeMillis");
          final int _cursorIndexOfDedupeKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dedupeKey");
          final int _cursorIndexOfCompanyName = CursorUtil.getColumnIndexOrThrow(_cursor, "companyName");
          final int _cursorIndexOfIsin = CursorUtil.getColumnIndexOrThrow(_cursor, "isin");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfStartClose = CursorUtil.getColumnIndexOrThrow(_cursor, "startClose");
          final int _cursorIndexOfEndClose = CursorUtil.getColumnIndexOrThrow(_cursor, "endClose");
          final int _cursorIndexOfPercentageChange = CursorUtil.getColumnIndexOrThrow(_cursor, "percentageChange");
          final int _cursorIndexOfDirection = CursorUtil.getColumnIndexOrThrow(_cursor, "direction");
          final int _cursorIndexOfTradingDays = CursorUtil.getColumnIndexOrThrow(_cursor, "tradingDays");
          final int _cursorIndexOfFastEma = CursorUtil.getColumnIndexOrThrow(_cursor, "fastEma");
          final int _cursorIndexOfSlowEma = CursorUtil.getColumnIndexOrThrow(_cursor, "slowEma");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfAvgVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "avgVolume");
          final List<ScanResultEntity> _result = new ArrayList<ScanResultEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScanResultEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSymbol;
            _tmpSymbol = _cursor.getString(_cursorIndexOfSymbol);
            final String _tmpPattern;
            _tmpPattern = _cursor.getString(_cursorIndexOfPattern);
            final String _tmpTimeframe;
            _tmpTimeframe = _cursor.getString(_cursorIndexOfTimeframe);
            final long _tmpDetectedAtMillis;
            _tmpDetectedAtMillis = _cursor.getLong(_cursorIndexOfDetectedAtMillis);
            final double _tmpCurrentPrice;
            _tmpCurrentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
            final Double _tmpOpenPrice;
            if (_cursor.isNull(_cursorIndexOfOpenPrice)) {
              _tmpOpenPrice = null;
            } else {
              _tmpOpenPrice = _cursor.getDouble(_cursorIndexOfOpenPrice);
            }
            final Double _tmpClosePrice;
            if (_cursor.isNull(_cursorIndexOfClosePrice)) {
              _tmpClosePrice = null;
            } else {
              _tmpClosePrice = _cursor.getDouble(_cursorIndexOfClosePrice);
            }
            final long _tmpCandleTimeMillis;
            _tmpCandleTimeMillis = _cursor.getLong(_cursorIndexOfCandleTimeMillis);
            final String _tmpDedupeKey;
            _tmpDedupeKey = _cursor.getString(_cursorIndexOfDedupeKey);
            final String _tmpCompanyName;
            if (_cursor.isNull(_cursorIndexOfCompanyName)) {
              _tmpCompanyName = null;
            } else {
              _tmpCompanyName = _cursor.getString(_cursorIndexOfCompanyName);
            }
            final String _tmpIsin;
            if (_cursor.isNull(_cursorIndexOfIsin)) {
              _tmpIsin = null;
            } else {
              _tmpIsin = _cursor.getString(_cursorIndexOfIsin);
            }
            final String _tmpStartDate;
            if (_cursor.isNull(_cursorIndexOfStartDate)) {
              _tmpStartDate = null;
            } else {
              _tmpStartDate = _cursor.getString(_cursorIndexOfStartDate);
            }
            final String _tmpEndDate;
            if (_cursor.isNull(_cursorIndexOfEndDate)) {
              _tmpEndDate = null;
            } else {
              _tmpEndDate = _cursor.getString(_cursorIndexOfEndDate);
            }
            final Double _tmpStartClose;
            if (_cursor.isNull(_cursorIndexOfStartClose)) {
              _tmpStartClose = null;
            } else {
              _tmpStartClose = _cursor.getDouble(_cursorIndexOfStartClose);
            }
            final Double _tmpEndClose;
            if (_cursor.isNull(_cursorIndexOfEndClose)) {
              _tmpEndClose = null;
            } else {
              _tmpEndClose = _cursor.getDouble(_cursorIndexOfEndClose);
            }
            final Double _tmpPercentageChange;
            if (_cursor.isNull(_cursorIndexOfPercentageChange)) {
              _tmpPercentageChange = null;
            } else {
              _tmpPercentageChange = _cursor.getDouble(_cursorIndexOfPercentageChange);
            }
            final String _tmpDirection;
            if (_cursor.isNull(_cursorIndexOfDirection)) {
              _tmpDirection = null;
            } else {
              _tmpDirection = _cursor.getString(_cursorIndexOfDirection);
            }
            final Integer _tmpTradingDays;
            if (_cursor.isNull(_cursorIndexOfTradingDays)) {
              _tmpTradingDays = null;
            } else {
              _tmpTradingDays = _cursor.getInt(_cursorIndexOfTradingDays);
            }
            final Double _tmpFastEma;
            if (_cursor.isNull(_cursorIndexOfFastEma)) {
              _tmpFastEma = null;
            } else {
              _tmpFastEma = _cursor.getDouble(_cursorIndexOfFastEma);
            }
            final Double _tmpSlowEma;
            if (_cursor.isNull(_cursorIndexOfSlowEma)) {
              _tmpSlowEma = null;
            } else {
              _tmpSlowEma = _cursor.getDouble(_cursorIndexOfSlowEma);
            }
            final Long _tmpVolume;
            if (_cursor.isNull(_cursorIndexOfVolume)) {
              _tmpVolume = null;
            } else {
              _tmpVolume = _cursor.getLong(_cursorIndexOfVolume);
            }
            final Double _tmpAvgVolume;
            if (_cursor.isNull(_cursorIndexOfAvgVolume)) {
              _tmpAvgVolume = null;
            } else {
              _tmpAvgVolume = _cursor.getDouble(_cursorIndexOfAvgVolume);
            }
            _item = new ScanResultEntity(_tmpId,_tmpSymbol,_tmpPattern,_tmpTimeframe,_tmpDetectedAtMillis,_tmpCurrentPrice,_tmpOpenPrice,_tmpClosePrice,_tmpCandleTimeMillis,_tmpDedupeKey,_tmpCompanyName,_tmpIsin,_tmpStartDate,_tmpEndDate,_tmpStartClose,_tmpEndClose,_tmpPercentageChange,_tmpDirection,_tmpTradingDays,_tmpFastEma,_tmpSlowEma,_tmpVolume,_tmpAvgVolume);
            _result.add(_item);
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
  public Object getAll(final Continuation<? super List<ScanResultEntity>> $completion) {
    final String _sql = "SELECT * FROM scan_results ORDER BY detectedAtMillis DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ScanResultEntity>>() {
      @Override
      @NonNull
      public List<ScanResultEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfPattern = CursorUtil.getColumnIndexOrThrow(_cursor, "pattern");
          final int _cursorIndexOfTimeframe = CursorUtil.getColumnIndexOrThrow(_cursor, "timeframe");
          final int _cursorIndexOfDetectedAtMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "detectedAtMillis");
          final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
          final int _cursorIndexOfOpenPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "openPrice");
          final int _cursorIndexOfClosePrice = CursorUtil.getColumnIndexOrThrow(_cursor, "closePrice");
          final int _cursorIndexOfCandleTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "candleTimeMillis");
          final int _cursorIndexOfDedupeKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dedupeKey");
          final int _cursorIndexOfCompanyName = CursorUtil.getColumnIndexOrThrow(_cursor, "companyName");
          final int _cursorIndexOfIsin = CursorUtil.getColumnIndexOrThrow(_cursor, "isin");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfStartClose = CursorUtil.getColumnIndexOrThrow(_cursor, "startClose");
          final int _cursorIndexOfEndClose = CursorUtil.getColumnIndexOrThrow(_cursor, "endClose");
          final int _cursorIndexOfPercentageChange = CursorUtil.getColumnIndexOrThrow(_cursor, "percentageChange");
          final int _cursorIndexOfDirection = CursorUtil.getColumnIndexOrThrow(_cursor, "direction");
          final int _cursorIndexOfTradingDays = CursorUtil.getColumnIndexOrThrow(_cursor, "tradingDays");
          final int _cursorIndexOfFastEma = CursorUtil.getColumnIndexOrThrow(_cursor, "fastEma");
          final int _cursorIndexOfSlowEma = CursorUtil.getColumnIndexOrThrow(_cursor, "slowEma");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfAvgVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "avgVolume");
          final List<ScanResultEntity> _result = new ArrayList<ScanResultEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScanResultEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSymbol;
            _tmpSymbol = _cursor.getString(_cursorIndexOfSymbol);
            final String _tmpPattern;
            _tmpPattern = _cursor.getString(_cursorIndexOfPattern);
            final String _tmpTimeframe;
            _tmpTimeframe = _cursor.getString(_cursorIndexOfTimeframe);
            final long _tmpDetectedAtMillis;
            _tmpDetectedAtMillis = _cursor.getLong(_cursorIndexOfDetectedAtMillis);
            final double _tmpCurrentPrice;
            _tmpCurrentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
            final Double _tmpOpenPrice;
            if (_cursor.isNull(_cursorIndexOfOpenPrice)) {
              _tmpOpenPrice = null;
            } else {
              _tmpOpenPrice = _cursor.getDouble(_cursorIndexOfOpenPrice);
            }
            final Double _tmpClosePrice;
            if (_cursor.isNull(_cursorIndexOfClosePrice)) {
              _tmpClosePrice = null;
            } else {
              _tmpClosePrice = _cursor.getDouble(_cursorIndexOfClosePrice);
            }
            final long _tmpCandleTimeMillis;
            _tmpCandleTimeMillis = _cursor.getLong(_cursorIndexOfCandleTimeMillis);
            final String _tmpDedupeKey;
            _tmpDedupeKey = _cursor.getString(_cursorIndexOfDedupeKey);
            final String _tmpCompanyName;
            if (_cursor.isNull(_cursorIndexOfCompanyName)) {
              _tmpCompanyName = null;
            } else {
              _tmpCompanyName = _cursor.getString(_cursorIndexOfCompanyName);
            }
            final String _tmpIsin;
            if (_cursor.isNull(_cursorIndexOfIsin)) {
              _tmpIsin = null;
            } else {
              _tmpIsin = _cursor.getString(_cursorIndexOfIsin);
            }
            final String _tmpStartDate;
            if (_cursor.isNull(_cursorIndexOfStartDate)) {
              _tmpStartDate = null;
            } else {
              _tmpStartDate = _cursor.getString(_cursorIndexOfStartDate);
            }
            final String _tmpEndDate;
            if (_cursor.isNull(_cursorIndexOfEndDate)) {
              _tmpEndDate = null;
            } else {
              _tmpEndDate = _cursor.getString(_cursorIndexOfEndDate);
            }
            final Double _tmpStartClose;
            if (_cursor.isNull(_cursorIndexOfStartClose)) {
              _tmpStartClose = null;
            } else {
              _tmpStartClose = _cursor.getDouble(_cursorIndexOfStartClose);
            }
            final Double _tmpEndClose;
            if (_cursor.isNull(_cursorIndexOfEndClose)) {
              _tmpEndClose = null;
            } else {
              _tmpEndClose = _cursor.getDouble(_cursorIndexOfEndClose);
            }
            final Double _tmpPercentageChange;
            if (_cursor.isNull(_cursorIndexOfPercentageChange)) {
              _tmpPercentageChange = null;
            } else {
              _tmpPercentageChange = _cursor.getDouble(_cursorIndexOfPercentageChange);
            }
            final String _tmpDirection;
            if (_cursor.isNull(_cursorIndexOfDirection)) {
              _tmpDirection = null;
            } else {
              _tmpDirection = _cursor.getString(_cursorIndexOfDirection);
            }
            final Integer _tmpTradingDays;
            if (_cursor.isNull(_cursorIndexOfTradingDays)) {
              _tmpTradingDays = null;
            } else {
              _tmpTradingDays = _cursor.getInt(_cursorIndexOfTradingDays);
            }
            final Double _tmpFastEma;
            if (_cursor.isNull(_cursorIndexOfFastEma)) {
              _tmpFastEma = null;
            } else {
              _tmpFastEma = _cursor.getDouble(_cursorIndexOfFastEma);
            }
            final Double _tmpSlowEma;
            if (_cursor.isNull(_cursorIndexOfSlowEma)) {
              _tmpSlowEma = null;
            } else {
              _tmpSlowEma = _cursor.getDouble(_cursorIndexOfSlowEma);
            }
            final Long _tmpVolume;
            if (_cursor.isNull(_cursorIndexOfVolume)) {
              _tmpVolume = null;
            } else {
              _tmpVolume = _cursor.getLong(_cursorIndexOfVolume);
            }
            final Double _tmpAvgVolume;
            if (_cursor.isNull(_cursorIndexOfAvgVolume)) {
              _tmpAvgVolume = null;
            } else {
              _tmpAvgVolume = _cursor.getDouble(_cursorIndexOfAvgVolume);
            }
            _item = new ScanResultEntity(_tmpId,_tmpSymbol,_tmpPattern,_tmpTimeframe,_tmpDetectedAtMillis,_tmpCurrentPrice,_tmpOpenPrice,_tmpClosePrice,_tmpCandleTimeMillis,_tmpDedupeKey,_tmpCompanyName,_tmpIsin,_tmpStartDate,_tmpEndDate,_tmpStartClose,_tmpEndClose,_tmpPercentageChange,_tmpDirection,_tmpTradingDays,_tmpFastEma,_tmpSlowEma,_tmpVolume,_tmpAvgVolume);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object countPatternSince(final String pattern, final long fromMillis,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM scan_results WHERE pattern = ? AND detectedAtMillis >= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, pattern);
    _argIndex = 2;
    _statement.bindLong(_argIndex, fromMillis);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
