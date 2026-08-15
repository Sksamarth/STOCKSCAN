package com.stockscanner.di;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import io.github.jan.supabase.SupabaseClient;
import io.github.jan.supabase.gotrue.Auth;
import io.github.jan.supabase.postgrest.Postgrest;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\tH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/stockscanner/di/SupabaseModule;", "", "()V", "SUPABASE_KEY", "", "SUPABASE_URL", "provideSupabaseAuth", "Lio/github/jan/supabase/gotrue/Auth;", "client", "Lio/github/jan/supabase/SupabaseClient;", "provideSupabaseClient", "provideSupabasePostgrest", "Lio/github/jan/supabase/postgrest/Postgrest;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class SupabaseModule {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String SUPABASE_URL = "https://ijjwvubddbtwdedqtixs.supabase.co";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String SUPABASE_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Imlqand2dWJkZGJ0d2RlZHF0aXhzIiwicm9sZSI6ImFub24iLCJpYXQiOjE3ODY3MTQyMjgsImV4cCI6MjEwMjI5MDIyOH0.vZdhnRk0AFycli84gBQUhoeJXfydDezwRhHHXcPOzv0";
    @org.jetbrains.annotations.NotNull()
    public static final com.stockscanner.di.SupabaseModule INSTANCE = null;
    
    private SupabaseModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final io.github.jan.supabase.SupabaseClient provideSupabaseClient() {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final io.github.jan.supabase.gotrue.Auth provideSupabaseAuth(@org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.SupabaseClient client) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final io.github.jan.supabase.postgrest.Postgrest provideSupabasePostgrest(@org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.SupabaseClient client) {
        return null;
    }
}