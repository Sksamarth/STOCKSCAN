package com.stockscanner.di;

import com.stockscanner.dao.UserPreferenceDao;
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
public final class AppModule_ProvideUserPreferenceDaoFactory implements Factory<UserPreferenceDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideUserPreferenceDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public UserPreferenceDao get() {
    return provideUserPreferenceDao(dbProvider.get());
  }

  public static AppModule_ProvideUserPreferenceDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideUserPreferenceDaoFactory(dbProvider);
  }

  public static UserPreferenceDao provideUserPreferenceDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideUserPreferenceDao(db));
  }
}
