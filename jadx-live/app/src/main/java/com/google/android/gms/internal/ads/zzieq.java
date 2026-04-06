package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzieq extends Exception {
    public zzieq(int i10, int i11) {
        super(androidx.compose.foundation.b.v(new StringBuilder(String.valueOf(i10).length() + 32 + String.valueOf(i11).length()), "Unpaired surrogate at index ", i10, " of ", i11));
    }
}
