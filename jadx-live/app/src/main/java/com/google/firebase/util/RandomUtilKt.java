package com.google.firebase.util;

import a5.a;
import e9.e0;
import e9.m0;
import java.util.ArrayList;
import kotlin.jvm.internal.s;
import w9.c;
import y9.e;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class RandomUtilKt {
    private static final String ALPHANUMERIC_ALPHABET = "23456789abcdefghjkmnpqrstvwxyz";

    private static /* synthetic */ void getALPHANUMERIC_ALPHABET$annotations() {
    }

    public static final String nextAlphanumericString(c cVar, int i10) {
        s.g(cVar, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(a.h(i10, "invalid length: ").toString());
        }
        f fVarH = h.h(0, i10);
        ArrayList arrayList = new ArrayList(e0.n(fVarH, 10));
        e it = fVarH.iterator();
        while (it.l) {
            it.nextInt();
            arrayList.add(Character.valueOf(ALPHANUMERIC_ALPHABET.charAt(cVar.c(30))));
        }
        return m0.G(arrayList, "", null, null, null, 62);
    }
}
