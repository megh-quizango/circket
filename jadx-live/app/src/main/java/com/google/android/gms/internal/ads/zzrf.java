package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrf extends Exception {
    public final boolean zza;

    public zzrf(int i10, int i11, int i12, int i13, int i14, zzv zzvVar, boolean z10, @Nullable Exception exc) {
        String strValueOf = String.valueOf(zzvVar);
        int length = String.valueOf(i11).length();
        int length2 = String.valueOf(i12).length();
        int length3 = String.valueOf(i13).length();
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 2 + length3 + 2 + String.valueOf(i14).length() + 2 + strValueOf.length());
        androidx.compose.foundation.b.B(sb, "AudioTrack init failed 0 Config(", i11, ", ", i12);
        androidx.compose.foundation.b.B(sb, ", ", i13, ", ", i14);
        super(androidx.compose.ui.graphics.vector.a.n(sb, ") ", strValueOf, ""), exc);
        this.zza = false;
    }
}
