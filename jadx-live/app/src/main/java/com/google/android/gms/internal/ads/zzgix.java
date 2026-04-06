package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgix implements zzikg {
    private final zzikp zza;
    private final zzikp zzb;

    private zzgix(zzikp zzikpVar, zzikp zzikpVar2) {
        this.zza = zzikpVar;
        this.zzb = zzikpVar2;
    }

    public static zzgix zza(zzikp zzikpVar, zzikp zzikpVar2) {
        return new zzgix(zzikpVar, zzikpVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbch zzbchVarZzb = zzfwe.zzb((Context) this.zza.zzb(), (zzfvh) this.zzb.zzb());
        zziko.zzb(zzbchVarZzb);
        return zzbchVarZzb;
    }
}
