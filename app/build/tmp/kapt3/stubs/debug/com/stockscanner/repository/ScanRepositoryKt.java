package com.stockscanner.repository;

import com.stockscanner.dao.ScanResultDao;
import com.stockscanner.dao.UserPreferenceDao;
import com.stockscanner.dao.WatchlistDao;
import com.stockscanner.entity.ScanResultEntity;
import com.stockscanner.entity.UserPreferenceEntity;
import com.stockscanner.entity.WatchlistStockEntity;
import com.stockscanner.model.PatternType;
import com.stockscanner.model.ScanResult;
import com.stockscanner.model.ScannerSettings;
import com.stockscanner.model.Timeframe;
import com.stockscanner.scanner.DojiScanner;
import com.stockscanner.scanner.HammerScanner;
import com.stockscanner.scanner.InvertedHammerScanner;
import com.stockscanner.scanner.PinBarScanner;
import com.stockscanner.scanner.ShootingStarScanner;
import com.stockscanner.utils.DateTimeUtils;
import com.stockscanner.utils.IndicatorUtils;
import kotlinx.coroutines.flow.Flow;
import java.time.LocalDate;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlinx.coroutines.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u0003*\u0004\u0018\u00010\u0004H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0001H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002\u00a8\u0006\u0006"}, d2 = {"toDomain", "Lcom/stockscanner/model/ScanResult;", "Lcom/stockscanner/entity/ScanResultEntity;", "Lcom/stockscanner/model/ScannerSettings;", "Lcom/stockscanner/entity/UserPreferenceEntity;", "toEntity", "app_debug"})
public final class ScanRepositoryKt {
    
    private static final com.stockscanner.model.ScanResult toDomain(com.stockscanner.entity.ScanResultEntity $this$toDomain) {
        return null;
    }
    
    private static final com.stockscanner.entity.ScanResultEntity toEntity(com.stockscanner.model.ScanResult $this$toEntity) {
        return null;
    }
    
    private static final com.stockscanner.model.ScannerSettings toDomain(com.stockscanner.entity.UserPreferenceEntity $this$toDomain) {
        return null;
    }
    
    private static final com.stockscanner.entity.UserPreferenceEntity toEntity(com.stockscanner.model.ScannerSettings $this$toEntity) {
        return null;
    }
}