package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfwz extends Exception {
    private final int zza;

    public zzfwz(int i10, String str) {
        super(str);
        this.zza = i10;
    }

    public final int zza() {
        return this.zza;
    }

    public zzfwz(int i10, Throwable th) {
        super(th);
        this.zza = i10;
    }
}
