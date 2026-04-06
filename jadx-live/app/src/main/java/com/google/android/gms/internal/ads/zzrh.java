package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrh extends Exception {
    public zzrh(long j10, long j11) {
        StringBuilder sb = new StringBuilder(String.valueOf(j11).length() + 63 + String.valueOf(j10).length());
        androidx.compose.foundation.b.C(sb, "Unexpected audio track timestamp discontinuity: expected ", j11, ", got ");
        sb.append(j10);
        super(sb.toString());
    }
}
