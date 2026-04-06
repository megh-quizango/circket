package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcmi implements zzikg {
    private final zzikp zza;

    private zzcmi(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzcmi zza(zzikp zzikpVar) {
        return new zzcmi(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        ApplicationInfo applicationInfo = ((zzcmj) this.zza).zza().getApplicationInfo();
        zziko.zzb(applicationInfo);
        return applicationInfo;
    }
}
