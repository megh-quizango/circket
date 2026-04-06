package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzetn implements zzikg {
    private final zzikp zza;

    private zzetn(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzetn zza(zzikp zzikpVar) {
        return new zzetn(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzetm((Set) this.zza.zzb());
    }
}
