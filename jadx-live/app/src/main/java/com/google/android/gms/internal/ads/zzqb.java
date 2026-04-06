package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqb extends Exception {
    public final int zza;
    public final boolean zzb;

    public zzqb(int i10, boolean z10) {
        super(androidx.compose.ui.graphics.vector.a.m(new StringBuilder(String.valueOf(i10).length() + 26), "AudioOutput write failed: ", i10));
        this.zzb = z10;
        this.zza = i10;
    }
}
