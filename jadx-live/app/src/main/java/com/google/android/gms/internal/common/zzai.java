package com.google.android.gms.internal.common;

import androidx.compose.ui.graphics.vector.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzai {
    public static Object[] zza(Object[] objArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(a.m(new StringBuilder(String.valueOf(i11).length() + 9), "at index ", i11));
            }
        }
        return objArr;
    }
}
