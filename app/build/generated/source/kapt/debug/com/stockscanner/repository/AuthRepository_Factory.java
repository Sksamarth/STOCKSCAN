package com.stockscanner.repository;

import com.stockscanner.utils.SecureSessionStore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.github.jan.supabase.SupabaseClient;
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

  private final Provider<SupabaseClient> clientProvider;

  public AuthRepository_Factory(Provider<SecureSessionStore> sessionStoreProvider,
      Provider<SupabaseClient> clientProvider) {
    this.sessionStoreProvider = sessionStoreProvider;
    this.clientProvider = clientProvider;
  }

  @Override
  public AuthRepository get() {
    return newInstance(sessionStoreProvider.get(), clientProvider.get());
  }

  public static AuthRepository_Factory create(Provider<SecureSessionStore> sessionStoreProvider,
      Provider<SupabaseClient> clientProvider) {
    return new AuthRepository_Factory(sessionStoreProvider, clientProvider);
  }

  public static AuthRepository newInstance(SecureSessionStore sessionStore, SupabaseClient client) {
    return new AuthRepository(sessionStore, client);
  }
}
