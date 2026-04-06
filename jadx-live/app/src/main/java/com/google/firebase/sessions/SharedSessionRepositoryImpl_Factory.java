package com.google.firebase.sessions;

import androidx.datastore.core.DataStore;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import com.google.firebase.sessions.settings.SessionsSettings;
import i9.j;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
@DaggerGenerated
public final class SharedSessionRepositoryImpl_Factory implements Factory<SharedSessionRepositoryImpl> {
    private final Provider<j> backgroundDispatcherProvider;
    private final Provider<ProcessDataManager> processDataManagerProvider;
    private final Provider<DataStore<SessionData>> sessionDataStoreProvider;
    private final Provider<SessionFirelogPublisher> sessionFirelogPublisherProvider;
    private final Provider<SessionGenerator> sessionGeneratorProvider;
    private final Provider<SessionsSettings> sessionsSettingsProvider;
    private final Provider<TimeProvider> timeProvider;

    public SharedSessionRepositoryImpl_Factory(Provider<SessionsSettings> provider, Provider<SessionGenerator> provider2, Provider<SessionFirelogPublisher> provider3, Provider<TimeProvider> provider4, Provider<DataStore<SessionData>> provider5, Provider<ProcessDataManager> provider6, Provider<j> provider7) {
        this.sessionsSettingsProvider = provider;
        this.sessionGeneratorProvider = provider2;
        this.sessionFirelogPublisherProvider = provider3;
        this.timeProvider = provider4;
        this.sessionDataStoreProvider = provider5;
        this.processDataManagerProvider = provider6;
        this.backgroundDispatcherProvider = provider7;
    }

    public static SharedSessionRepositoryImpl_Factory create(Provider<SessionsSettings> provider, Provider<SessionGenerator> provider2, Provider<SessionFirelogPublisher> provider3, Provider<TimeProvider> provider4, Provider<DataStore<SessionData>> provider5, Provider<ProcessDataManager> provider6, Provider<j> provider7) {
        return new SharedSessionRepositoryImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static SharedSessionRepositoryImpl newInstance(SessionsSettings sessionsSettings, SessionGenerator sessionGenerator, SessionFirelogPublisher sessionFirelogPublisher, TimeProvider timeProvider, DataStore<SessionData> dataStore, ProcessDataManager processDataManager, j jVar) {
        return new SharedSessionRepositoryImpl(sessionsSettings, sessionGenerator, sessionFirelogPublisher, timeProvider, dataStore, processDataManager, jVar);
    }

    @Override // javax.inject.Provider
    public SharedSessionRepositoryImpl get() {
        return newInstance(this.sessionsSettingsProvider.get(), this.sessionGeneratorProvider.get(), this.sessionFirelogPublisherProvider.get(), this.timeProvider.get(), this.sessionDataStoreProvider.get(), this.processDataManagerProvider.get(), this.backgroundDispatcherProvider.get());
    }
}
