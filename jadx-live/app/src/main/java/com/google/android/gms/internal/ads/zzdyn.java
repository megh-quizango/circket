package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdyn implements zzikg {
    private final zzikp zza;

    private zzdyn(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzdyn zza(zzikp zzikpVar) {
        return new zzdyn(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdym((Clock) this.zza.zzb());
    }
}
