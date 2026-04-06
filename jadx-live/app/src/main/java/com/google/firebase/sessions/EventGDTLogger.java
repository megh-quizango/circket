package com.google.firebase.sessions;

import android.util.Log;
import com.google.firebase.inject.Provider;
import g3.z;
import javax.inject.Inject;
import javax.inject.Singleton;
import k1.f;
import k1.h;
import k1.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import n1.y;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@Singleton
public final class EventGDTLogger implements EventGDTLoggerInterface {
    private static final String AQS_LOG_SOURCE = "FIREBASE_APPQUALITY_SESSION";
    public static final Companion Companion = new Companion(null);
    private final Provider<j> transportFactoryProvider;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public EventGDTLogger(Provider<j> transportFactoryProvider) {
        s.g(transportFactoryProvider, "transportFactoryProvider");
        this.transportFactoryProvider = transportFactoryProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] encode(SessionEvent sessionEvent) {
        String strEncode = SessionEvents.INSTANCE.getSESSION_EVENT_ENCODER$com_google_firebase_firebase_sessions().encode(sessionEvent);
        s.f(strEncode, "encode(...)");
        Log.d(FirebaseSessions.TAG, "Session Event Type: " + sessionEvent.getEventType().name());
        byte[] bytes = strEncode.getBytes(ba.c.f904a);
        s.f(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // com.google.firebase.sessions.EventGDTLoggerInterface
    public void log(SessionEvent sessionEvent) {
        s.g(sessionEvent, "sessionEvent");
        ((y) this.transportFactoryProvider.get()).a(AQS_LOG_SOURCE, new k1.c("json"), new h() { // from class: com.google.firebase.sessions.a
            @Override // k1.h
            public final Object apply(Object obj) {
                return this.f1556j.encode((SessionEvent) obj);
            }
        }).a(new k1.a(sessionEvent, f.f2449j, null), new z(1));
    }
}
