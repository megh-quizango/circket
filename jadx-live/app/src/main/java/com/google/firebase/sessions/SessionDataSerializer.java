package com.google.firebase.sessions;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import ba.y;
import d9.r0;
import ea.f0;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import ua.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@Singleton
public final class SessionDataSerializer implements Serializer<SessionData> {
    private final SessionGenerator sessionGenerator;

    @Inject
    public SessionDataSerializer(SessionGenerator sessionGenerator) {
        s.g(sessionGenerator, "sessionGenerator");
        this.sessionGenerator = sessionGenerator;
    }

    @Override // androidx.datastore.core.Serializer
    public Object readFrom(InputStream inputStream, i9.e<? super SessionData> eVar) throws CorruptionException {
        try {
            b.a aVar = ua.b.d;
            String strJ = y.j(f0.S(inputStream));
            aVar.getClass();
            return (SessionData) aVar.a(SessionData.Companion.serializer(), strJ);
        } catch (Exception e) {
            throw new CorruptionException("Cannot parse session data", e);
        }
    }

    @Override // androidx.datastore.core.Serializer
    public /* bridge */ /* synthetic */ Object writeTo(SessionData sessionData, OutputStream outputStream, i9.e eVar) {
        return writeTo2(sessionData, outputStream, (i9.e<? super r0>) eVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.datastore.core.Serializer
    public SessionData getDefaultValue() {
        return new SessionData(this.sessionGenerator.generateNewSession(null), (Time) null, (Map) null, 6, (k) null);
    }

    /* JADX INFO: renamed from: writeTo, reason: avoid collision after fix types in other method */
    public Object writeTo2(SessionData sessionData, OutputStream outputStream, i9.e<? super r0> eVar) throws IOException {
        byte[] bytes = ua.b.d.b(SessionData.Companion.serializer(), sessionData).getBytes(ba.c.f904a);
        s.f(bytes, "getBytes(...)");
        outputStream.write(bytes);
        return r0.f1833a;
    }
}
