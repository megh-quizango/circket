package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdlf implements zzikg {
    private final zzdkr zza;
    private final zzikp zzb;

    private zzdlf(zzdkr zzdkrVar, zzikp zzikpVar) {
        this.zza = zzdkrVar;
        this.zzb = zzikpVar;
    }

    public static zzdlf zza(zzdkr zzdkrVar, zzikp zzikpVar) {
        return new zzdlf(zzdkrVar, zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setZze = this.zza.zze((zzczw) this.zzb.zzb());
        zziko.zzb(setZze);
        return setZze;
    }
}
