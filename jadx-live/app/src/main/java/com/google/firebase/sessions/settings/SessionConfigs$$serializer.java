package com.google.firebase.sessions.settings;

import d9.e;
import kotlin.jvm.internal.s;
import pa.b;
import pa.j;
import qa.a;
import ra.p;
import sa.c;
import sa.d;
import sa.f;
import ta.e0;
import ta.h;
import ta.k0;
import ta.t;
import ta.u0;
import ta.w0;
import ta.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@e
public /* synthetic */ class SessionConfigs$$serializer implements z {
    public static final SessionConfigs$$serializer INSTANCE;
    private static final p descriptor;

    static {
        SessionConfigs$$serializer sessionConfigs$$serializer = new SessionConfigs$$serializer();
        INSTANCE = sessionConfigs$$serializer;
        w0 w0Var = new w0("com.google.firebase.sessions.settings.SessionConfigs", sessionConfigs$$serializer, 5);
        w0Var.j("sessionsEnabled", false);
        w0Var.j("sessionSamplingRate", false);
        w0Var.j("sessionTimeoutSeconds", false);
        w0Var.j("cacheDurationSeconds", false);
        w0Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = w0Var;
    }

    private SessionConfigs$$serializer() {
    }

    @Override // ta.z
    public final b[] childSerializers() {
        b bVarC = a.c(h.f3674a);
        b bVarC2 = a.c(t.f3700a);
        e0 e0Var = e0.f3671a;
        return new b[]{bVarC, bVarC2, a.c(e0Var), a.c(e0Var), a.c(k0.f3682a)};
    }

    @Override // pa.a
    public final SessionConfigs deserialize(sa.e decoder) {
        int i10;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Long l;
        s.g(decoder, "decoder");
        p pVar = descriptor;
        c cVarBeginStructure = decoder.beginStructure(pVar);
        Boolean bool2 = null;
        if (cVarBeginStructure.decodeSequentially()) {
            Boolean bool3 = (Boolean) cVarBeginStructure.decodeNullableSerializableElement(pVar, 0, h.f3674a, null);
            Double d10 = (Double) cVarBeginStructure.decodeNullableSerializableElement(pVar, 1, t.f3700a, null);
            e0 e0Var = e0.f3671a;
            Integer num3 = (Integer) cVarBeginStructure.decodeNullableSerializableElement(pVar, 2, e0Var, null);
            bool = bool3;
            num2 = (Integer) cVarBeginStructure.decodeNullableSerializableElement(pVar, 3, e0Var, null);
            l = (Long) cVarBeginStructure.decodeNullableSerializableElement(pVar, 4, k0.f3682a, null);
            num = num3;
            d = d10;
            i10 = 31;
        } else {
            boolean z10 = true;
            int i11 = 0;
            Double d11 = null;
            Integer num4 = null;
            Integer num5 = null;
            Long l4 = null;
            while (z10) {
                int iDecodeElementIndex = cVarBeginStructure.decodeElementIndex(pVar);
                if (iDecodeElementIndex == -1) {
                    z10 = false;
                } else if (iDecodeElementIndex == 0) {
                    bool2 = (Boolean) cVarBeginStructure.decodeNullableSerializableElement(pVar, 0, h.f3674a, bool2);
                    i11 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    d11 = (Double) cVarBeginStructure.decodeNullableSerializableElement(pVar, 1, t.f3700a, d11);
                    i11 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    num4 = (Integer) cVarBeginStructure.decodeNullableSerializableElement(pVar, 2, e0.f3671a, num4);
                    i11 |= 4;
                } else if (iDecodeElementIndex == 3) {
                    num5 = (Integer) cVarBeginStructure.decodeNullableSerializableElement(pVar, 3, e0.f3671a, num5);
                    i11 |= 8;
                } else {
                    if (iDecodeElementIndex != 4) {
                        throw new j(iDecodeElementIndex);
                    }
                    l4 = (Long) cVarBeginStructure.decodeNullableSerializableElement(pVar, 4, k0.f3682a, l4);
                    i11 |= 16;
                }
            }
            i10 = i11;
            bool = bool2;
            d = d11;
            num = num4;
            num2 = num5;
            l = l4;
        }
        cVarBeginStructure.endStructure(pVar);
        return new SessionConfigs(i10, bool, d, num, num2, l, null);
    }

    @Override // pa.i, pa.a
    public final p getDescriptor() {
        return descriptor;
    }

    @Override // pa.i
    public final void serialize(f encoder, SessionConfigs value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        p pVar = descriptor;
        d dVarBeginStructure = encoder.beginStructure(pVar);
        SessionConfigs.write$Self$com_google_firebase_firebase_sessions(value, dVarBeginStructure, pVar);
        dVarBeginStructure.endStructure(pVar);
    }

    @Override // ta.z
    public b[] typeParametersSerializers() {
        return u0.b;
    }
}
