package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class zzecr extends Exception {
    private final int zza;

    public zzecr(int i10) {
        this.zza = i10;
    }

    public final int zza() {
        return this.zza;
    }

    public zzecr(int i10, String str) {
        super(str);
        this.zza = i10;
    }

    public zzecr(int i10, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }
}
