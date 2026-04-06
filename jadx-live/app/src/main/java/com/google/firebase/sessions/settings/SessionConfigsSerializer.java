package com.google.firebase.sessions.settings;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import ba.c;
import ba.y;
import d9.r0;
import ea.f0;
import i9.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.s;
import ua.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionConfigsSerializer implements Serializer<SessionConfigs> {
    public static final SessionConfigsSerializer INSTANCE = new SessionConfigsSerializer();
    private static final SessionConfigs defaultValue = new SessionConfigs(null, null, null, null, null);

    private SessionConfigsSerializer() {
    }

    @Override // androidx.datastore.core.Serializer
    public Object readFrom(InputStream inputStream, e<? super SessionConfigs> eVar) throws CorruptionException {
        try {
            b.a aVar = b.d;
            String strJ = y.j(f0.S(inputStream));
            aVar.getClass();
            return (SessionConfigs) aVar.a(SessionConfigs.Companion.serializer(), strJ);
        } catch (Exception e) {
            throw new CorruptionException("Cannot parse session configs", e);
        }
    }

    @Override // androidx.datastore.core.Serializer
    public /* bridge */ /* synthetic */ Object writeTo(SessionConfigs sessionConfigs, OutputStream outputStream, e eVar) {
        return writeTo2(sessionConfigs, outputStream, (e<? super r0>) eVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.datastore.core.Serializer
    public SessionConfigs getDefaultValue() {
        return defaultValue;
    }

    /* JADX INFO: renamed from: writeTo, reason: avoid collision after fix types in other method */
    public Object writeTo2(SessionConfigs sessionConfigs, OutputStream outputStream, e<? super r0> eVar) throws IOException {
        byte[] bytes = b.d.b(SessionConfigs.Companion.serializer(), sessionConfigs).getBytes(c.f904a);
        s.f(bytes, "getBytes(...)");
        outputStream.write(bytes);
        return r0.f1833a;
    }
}
