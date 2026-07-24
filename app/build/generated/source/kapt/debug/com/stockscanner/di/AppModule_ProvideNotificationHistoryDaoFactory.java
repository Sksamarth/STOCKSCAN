package com.stockscanner.di;

import com.stockscanner.dao.NotificationHistoryDao;
import com.stockscanner.database.AppDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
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
public final class AppModule_ProvideNotificationHistoryDaoFactory implements Factory<NotificationHistoryDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideNotificationHistoryDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public NotificationHistoryDao get() {
    return provideNotificationHistoryDao(dbProvider.get());
  }

  public static AppModule_ProvideNotificationHistoryDaoFactory create(
      Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideNotificationHistoryDaoFactory(dbProvider);
  }

  public static NotificationHistoryDao provideNotificationHistoryDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNotificationHistoryDao(db));
  }
}
