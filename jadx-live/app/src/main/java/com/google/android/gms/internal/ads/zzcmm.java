package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcmm implements zzikg {
    private final zzcmc zza;

    private zzcmm(zzcmc zzcmcVar) {
        this.zza = zzcmcVar;
    }

    public static zzcmm zzc(zzcmc zzcmcVar) {
        return new zzcmm(zzcmcVar);
    }

    public final zzbjy zza() {
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return this.zza.zzh();
    }
}
