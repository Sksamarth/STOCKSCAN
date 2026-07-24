package com.stockscanner.notification;

import android.content.Context;
import com.stockscanner.dao.NotificationHistoryDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class StockNotificationManager_Factory implements Factory<StockNotificationManager> {
  private final Provider<Context> contextProvider;

  private final Provider<NotificationHistoryDao> historyDaoProvider;

  public StockNotificationManager_Factory(Provider<Context> contextProvider,
      Provider<NotificationHistoryDao> historyDaoProvider) {
    this.contextProvider = contextProvider;
    this.historyDaoProvider = historyDaoProvider;
  }

  @Override
  public StockNotificationManager get() {
    return newInstance(contextProvider.get(), historyDaoProvider.get());
  }

  public static StockNotificationManager_Factory create(Provider<Context> contextProvider,
      Provider<NotificationHistoryDao> historyDaoProvider) {
    return new StockNotificationManager_Factory(contextProvider, historyDaoProvider);
  }

  public static StockNotificationManager newInstance(Context context,
      NotificationHistoryDao historyDao) {
    return new StockNotificationManager(context, historyDao);
  }
}
