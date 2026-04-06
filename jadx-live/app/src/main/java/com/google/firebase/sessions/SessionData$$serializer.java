package com.google.firebase.sessions;

import java.util.Map;
import kotlin.jvm.internal.s;
import pa.j;
import ra.p;
import sa.f;
import ta.e1;
import ta.u0;
import ta.w0;
import ta.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@d9.e
public /* synthetic */ class SessionData$$serializer implements z {
    public static final SessionData$$serializer INSTANCE;
    private static final p descriptor;

    static {
        SessionData$$serializer sessionData$$serializer = new SessionData$$serializer();
        INSTANCE = sessionData$$serializer;
        w0 w0Var = new w0("com.google.firebase.sessions.SessionData", sessionData$$serializer, 3);
        w0Var.j("sessionDetails", false);
        w0Var.j("backgroundTime", true);
        w0Var.j("processDataMap", true);
        descriptor = w0Var;
    }

    private SessionData$$serializer() {
    }

    @Override // ta.z
    public final pa.b[] childSerializers() {
        return new pa.b[]{SessionDetails$$serializer.INSTANCE, qa.a.c(Time$$serializer.INSTANCE), qa.a.c(SessionData.$childSerializers[2])};
    }

    @Override // pa.a
    public final SessionData deserialize(sa.e decoder) {
        int i10;
        SessionDetails sessionDetails;
        Time time;
        Map map;
        s.g(decoder, "decoder");
        p pVar = descriptor;
        sa.c cVarBeginStructure = decoder.beginStructure(pVar);
        pa.b[] bVarArr = SessionData.$childSerializers;
        SessionDetails sessionDetails2 = null;
        if (cVarBeginStructure.decodeSequentially()) {
            SessionDetails sessionDetails3 = (SessionDetails) cVarBeginStructure.decodeSerializableElement(pVar, 0, SessionDetails$$serializer.INSTANCE, null);
            Time time2 = (Time) cVarBeginStructure.decodeNullableSerializableElement(pVar, 1, Time$$serializer.INSTANCE, null);
            map = (Map) cVarBeginStructure.decodeNullableSerializableElement(pVar, 2, bVarArr[2], null);
            sessionDetails = sessionDetails3;
            i10 = 7;
            time = time2;
        } else {
            boolean z10 = true;
            int i11 = 0;
            Time time3 = null;
            Map map2 = null;
            while (z10) {
                int iDecodeElementIndex = cVarBeginStructure.decodeElementIndex(pVar);
                if (iDecodeElementIndex == -1) {
                    z10 = false;
                } else if (iDecodeElementIndex == 0) {
                    sessionDetails2 = (SessionDetails) cVarBeginStructure.decodeSerializableElement(pVar, 0, SessionDetails$$serializer.INSTANCE, sessionDetails2);
                    i11 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    time3 = (Time) cVarBeginStructure.decodeNullableSerializableElement(pVar, 1, Time$$serializer.INSTANCE, time3);
                    i11 |= 2;
                } else {
                    if (iDecodeElementIndex != 2) {
                        throw new j(iDecodeElementIndex);
                    }
                    map2 = (Map) cVarBeginStructure.decodeNullableSerializableElement(pVar, 2, bVarArr[2], map2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            sessionDetails = sessionDetails2;
            time = time3;
            map = map2;
        }
        cVarBeginStructure.endStructure(pVar);
        return new SessionData(i10, sessionDetails, time, map, (e1) null);
    }

    @Override // pa.i, pa.a
    public final p getDescriptor() {
        return descriptor;
    }

    @Override // pa.i
    public final void serialize(f encoder, SessionData value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        p pVar = descriptor;
        sa.d dVarBeginStructure = encoder.beginStructure(pVar);
        SessionData.write$Self$com_google_firebase_firebase_sessions(value, dVarBeginStructure, pVar);
        dVarBeginStructure.endStructure(pVar);
    }

    @Override // ta.z
    public pa.b[] typeParametersSerializers() {
        return u0.b;
    }
}
