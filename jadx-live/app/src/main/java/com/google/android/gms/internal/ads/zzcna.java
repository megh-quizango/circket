package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcna implements zzikg {
    private final zzcmc zza;

    private zzcna(zzcmc zzcmcVar) {
        this.zza = zzcmcVar;
    }

    public static zzcna zzc(zzcmc zzcmcVar) {
        return new zzcna(zzcmcVar);
    }

    public static VersionInfoParcel zzd(zzcmc zzcmcVar) {
        VersionInfoParcel versionInfoParcelZzd = zzcmcVar.zzd();
        zziko.zzb(versionInfoParcelZzd);
        return versionInfoParcelZzd;
    }

    public final VersionInfoParcel zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
