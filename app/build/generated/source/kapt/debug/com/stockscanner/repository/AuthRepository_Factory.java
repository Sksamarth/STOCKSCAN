package com.stockscanner.repository;

import com.stockscanner.utils.SecureSessionStore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AuthRepository_Factory implements Factory<AuthRepository> {
  private final Provider<SecureSessionStore> sessionStoreProvider;

  public AuthRepository_Factory(Provider<SecureSessionStore> sessionStoreProvider) {
    this.sessionStoreProvider = sessionStoreProvider;
  }

  @Override
  public AuthRepository get() {
    return newInstance(sessionStoreProvider.get());
  }

  public static AuthRepository_Factory create(Provider<SecureSessionStore> sessionStoreProvider) {
    return new AuthRepository_Factory(sessionStoreProvider);
  }

  public static AuthRepository newInstance(SecureSessionStore sessionStore) {
    return new AuthRepository(sessionStore);
  }
}
