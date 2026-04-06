package com.google.android.gms.internal.ads;

import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zzauq implements Supplier {
    private final /* synthetic */ int zzc;
    public static final /* synthetic */ zzauq zzb = new zzauq(1);
    static final /* synthetic */ zzauq zza = new zzauq(0);

    private /* synthetic */ zzauq(int i10) {
        this.zzc = i10;
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return this.zzc != 0 ? zzavg.zza(null) : new zzaut();
    }
}
