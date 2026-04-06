package com.google.firebase.sessions;

import kotlin.jvm.internal.s;
import pa.j;
import ra.p;
import sa.f;
import ta.k0;
import ta.u0;
import ta.w0;
import ta.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@d9.e
public /* synthetic */ class Time$$serializer implements z {
    public static final Time$$serializer INSTANCE;
    private static final p descriptor;

    static {
        Time$$serializer time$$serializer = new Time$$serializer();
        INSTANCE = time$$serializer;
        w0 w0Var = new w0("com.google.firebase.sessions.Time", time$$serializer, 3);
        w0Var.j("ms", false);
        w0Var.j("us", true);
        w0Var.j("seconds", true);
        descriptor = w0Var;
    }

    private Time$$serializer() {
    }

    @Override // ta.z
    public final pa.b[] childSerializers() {
        k0 k0Var = k0.f3682a;
        return new pa.b[]{k0Var, k0Var, k0Var};
    }

    @Override // pa.a
    public final Time deserialize(sa.e decoder) {
        int i10;
        long jDecodeLongElement;
        long j10;
        long j11;
        s.g(decoder, "decoder");
        p pVar = descriptor;
        sa.c cVarBeginStructure = decoder.beginStructure(pVar);
        if (cVarBeginStructure.decodeSequentially()) {
            long jDecodeLongElement2 = cVarBeginStructure.decodeLongElement(pVar, 0);
            long jDecodeLongElement3 = cVarBeginStructure.decodeLongElement(pVar, 1);
            jDecodeLongElement = cVarBeginStructure.decodeLongElement(pVar, 2);
            i10 = 7;
            j10 = jDecodeLongElement2;
            j11 = jDecodeLongElement3;
        } else {
            long jDecodeLongElement4 = 0;
            boolean z10 = true;
            int i11 = 0;
            long jDecodeLongElement5 = 0;
            long jDecodeLongElement6 = 0;
            while (z10) {
                int iDecodeElementIndex = cVarBeginStructure.decodeElementIndex(pVar);
                if (iDecodeElementIndex == -1) {
                    z10 = false;
                } else if (iDecodeElementIndex == 0) {
                    jDecodeLongElement5 = cVarBeginStructure.decodeLongElement(pVar, 0);
                    i11 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    jDecodeLongElement6 = cVarBeginStructure.decodeLongElement(pVar, 1);
                    i11 |= 2;
                } else {
                    if (iDecodeElementIndex != 2) {
                        throw new j(iDecodeElementIndex);
                    }
                    jDecodeLongElement4 = cVarBeginStructure.decodeLongElement(pVar, 2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            jDecodeLongElement = jDecodeLongElement4;
            j10 = jDecodeLongElement5;
            j11 = jDecodeLongElement6;
        }
        cVarBeginStructure.endStructure(pVar);
        return new Time(i10, j10, j11, jDecodeLongElement, null);
    }

    @Override // pa.i, pa.a
    public final p getDescriptor() {
        return descriptor;
    }

    @Override // pa.i
    public final void serialize(f encoder, Time value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        p pVar = descriptor;
        sa.d dVarBeginStructure = encoder.beginStructure(pVar);
        Time.write$Self$com_google_firebase_firebase_sessions(value, dVarBeginStructure, pVar);
        dVarBeginStructure.endStructure(pVar);
    }

    @Override // ta.z
    public pa.b[] typeParametersSerializers() {
        return u0.b;
    }
}
