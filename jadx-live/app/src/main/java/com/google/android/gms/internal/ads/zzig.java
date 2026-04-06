package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzig extends IllegalStateException {
    public zzig(int i10, int i11) {
        StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 21 + String.valueOf(i11).length() + 1);
        androidx.compose.foundation.b.B(sb, "Buffer too small (", i10, " < ", i11);
        sb.append(")");
        super(sb.toString());
    }
}
