package com.google.firebase.sessions;

import kotlin.jvm.internal.s;
import pa.j;
import ra.p;
import sa.f;
import ta.e0;
import ta.i1;
import ta.k0;
import ta.u0;
import ta.w0;
import ta.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@d9.e
public /* synthetic */ class SessionDetails$$serializer implements z {
    public static final SessionDetails$$serializer INSTANCE;
    private static final p descriptor;

    static {
        SessionDetails$$serializer sessionDetails$$serializer = new SessionDetails$$serializer();
        INSTANCE = sessionDetails$$serializer;
        w0 w0Var = new w0("com.google.firebase.sessions.SessionDetails", sessionDetails$$serializer, 4);
        w0Var.j("sessionId", false);
        w0Var.j("firstSessionId", false);
        w0Var.j("sessionIndex", false);
        w0Var.j("sessionStartTimestampUs", false);
        descriptor = w0Var;
    }

    private SessionDetails$$serializer() {
    }

    @Override // ta.z
    public final pa.b[] childSerializers() {
        i1 i1Var = i1.f3679a;
        return new pa.b[]{i1Var, i1Var, e0.f3671a, k0.f3682a};
    }

    @Override // pa.a
    public final SessionDetails deserialize(sa.e decoder) {
        String strDecodeStringElement;
        int i10;
        int iDecodeIntElement;
        String str;
        long jDecodeLongElement;
        s.g(decoder, "decoder");
        p pVar = descriptor;
        sa.c cVarBeginStructure = decoder.beginStructure(pVar);
        if (cVarBeginStructure.decodeSequentially()) {
            strDecodeStringElement = cVarBeginStructure.decodeStringElement(pVar, 0);
            String strDecodeStringElement2 = cVarBeginStructure.decodeStringElement(pVar, 1);
            i10 = 15;
            iDecodeIntElement = cVarBeginStructure.decodeIntElement(pVar, 2);
            str = strDecodeStringElement2;
            jDecodeLongElement = cVarBeginStructure.decodeLongElement(pVar, 3);
        } else {
            strDecodeStringElement = null;
            String strDecodeStringElement3 = null;
            boolean z10 = true;
            long jDecodeLongElement2 = 0;
            int i11 = 0;
            int iDecodeIntElement2 = 0;
            while (z10) {
                int iDecodeElementIndex = cVarBeginStructure.decodeElementIndex(pVar);
                if (iDecodeElementIndex == -1) {
                    z10 = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement = cVarBeginStructure.decodeStringElement(pVar, 0);
                    i11 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    strDecodeStringElement3 = cVarBeginStructure.decodeStringElement(pVar, 1);
                    i11 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    iDecodeIntElement2 = cVarBeginStructure.decodeIntElement(pVar, 2);
                    i11 |= 4;
                } else {
                    if (iDecodeElementIndex != 3) {
                        throw new j(iDecodeElementIndex);
                    }
                    jDecodeLongElement2 = cVarBeginStructure.decodeLongElement(pVar, 3);
                    i11 |= 8;
                }
            }
            i10 = i11;
            iDecodeIntElement = iDecodeIntElement2;
            str = strDecodeStringElement3;
            jDecodeLongElement = jDecodeLongElement2;
        }
        String str2 = strDecodeStringElement;
        cVarBeginStructure.endStructure(pVar);
        return new SessionDetails(i10, str2, str, iDecodeIntElement, jDecodeLongElement, null);
    }

    @Override // pa.i, pa.a
    public final p getDescriptor() {
        return descriptor;
    }

    @Override // pa.i
    public final void serialize(f encoder, SessionDetails value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        p pVar = descriptor;
        sa.d dVarBeginStructure = encoder.beginStructure(pVar);
        SessionDetails.write$Self$com_google_firebase_firebase_sessions(value, dVarBeginStructure, pVar);
        dVarBeginStructure.endStructure(pVar);
    }

    @Override // ta.z
    public pa.b[] typeParametersSerializers() {
        return u0.b;
    }
}
