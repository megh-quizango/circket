package com.google.firebase.sessions;

import kotlin.jvm.internal.s;
import pa.j;
import ra.p;
import sa.f;
import ta.e0;
import ta.i1;
import ta.u0;
import ta.w0;
import ta.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@d9.e
public /* synthetic */ class ProcessData$$serializer implements z {
    public static final ProcessData$$serializer INSTANCE;
    private static final p descriptor;

    static {
        ProcessData$$serializer processData$$serializer = new ProcessData$$serializer();
        INSTANCE = processData$$serializer;
        w0 w0Var = new w0("com.google.firebase.sessions.ProcessData", processData$$serializer, 2);
        w0Var.j("pid", false);
        w0Var.j("uuid", false);
        descriptor = w0Var;
    }

    private ProcessData$$serializer() {
    }

    @Override // ta.z
    public final pa.b[] childSerializers() {
        return new pa.b[]{e0.f3671a, i1.f3679a};
    }

    @Override // pa.a
    public final ProcessData deserialize(sa.e decoder) {
        int iDecodeIntElement;
        String strDecodeStringElement;
        int i10;
        s.g(decoder, "decoder");
        p pVar = descriptor;
        sa.c cVarBeginStructure = decoder.beginStructure(pVar);
        if (cVarBeginStructure.decodeSequentially()) {
            iDecodeIntElement = cVarBeginStructure.decodeIntElement(pVar, 0);
            strDecodeStringElement = cVarBeginStructure.decodeStringElement(pVar, 1);
            i10 = 3;
        } else {
            boolean z10 = true;
            iDecodeIntElement = 0;
            int i11 = 0;
            String strDecodeStringElement2 = null;
            while (z10) {
                int iDecodeElementIndex = cVarBeginStructure.decodeElementIndex(pVar);
                if (iDecodeElementIndex == -1) {
                    z10 = false;
                } else if (iDecodeElementIndex == 0) {
                    iDecodeIntElement = cVarBeginStructure.decodeIntElement(pVar, 0);
                    i11 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        throw new j(iDecodeElementIndex);
                    }
                    strDecodeStringElement2 = cVarBeginStructure.decodeStringElement(pVar, 1);
                    i11 |= 2;
                }
            }
            strDecodeStringElement = strDecodeStringElement2;
            i10 = i11;
        }
        cVarBeginStructure.endStructure(pVar);
        return new ProcessData(i10, iDecodeIntElement, strDecodeStringElement, null);
    }

    @Override // pa.i, pa.a
    public final p getDescriptor() {
        return descriptor;
    }

    @Override // pa.i
    public final void serialize(f encoder, ProcessData value) {
        s.g(encoder, "encoder");
        s.g(value, "value");
        p pVar = descriptor;
        sa.d dVarBeginStructure = encoder.beginStructure(pVar);
        ProcessData.write$Self$com_google_firebase_firebase_sessions(value, dVarBeginStructure, pVar);
        dVarBeginStructure.endStructure(pVar);
    }

    @Override // ta.z
    public pa.b[] typeParametersSerializers() {
        return u0.b;
    }
}
