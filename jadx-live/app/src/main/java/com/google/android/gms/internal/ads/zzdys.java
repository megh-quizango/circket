package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdys implements zzikg {
    private final zzdyo zza;
    private final zzikp zzb;

    private zzdys(zzdyo zzdyoVar, zzikp zzikpVar, zzikp zzikpVar2) {
        this.zza = zzdyoVar;
        this.zzb = zzikpVar;
    }

    public static zzdys zza(zzdyo zzdyoVar, zzikp zzikpVar, zzikp zzikpVar2) {
        return new zzdys(zzdyoVar, zzikpVar, zzikpVar2);
    }

    public static Set zzc(zzdyo zzdyoVar, zzdyy zzdyyVar, Executor executor) {
        Set setZzd = zzdyo.zzd(zzdyyVar, executor);
        zziko.zzb(setZzd);
        return setZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc(this.zza, (zzdyy) this.zzb.zzb(), zzfmk.zzc());
    }
}
