package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcmh implements zzikg {
    private final zzcmc zza;

    private zzcmh(zzcmc zzcmcVar) {
        this.zza = zzcmcVar;
    }

    public static zzcmh zzc(zzcmc zzcmcVar) {
        return new zzcmh(zzcmcVar);
    }

    public static Context zzd(zzcmc zzcmcVar) {
        Context contextZzb = zzcmcVar.zzb();
        zziko.zzb(contextZzb);
        return contextZzb;
    }

    public final Context zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
