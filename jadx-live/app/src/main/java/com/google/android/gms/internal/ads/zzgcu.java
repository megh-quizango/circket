package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgcu implements zzikg {
    private final zzikp zza;

    private zzgcu(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzgcu zza(zzikp zzikpVar) {
        return new zzgcu(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzgdc((ExecutorService) this.zza.zzb());
    }
}
