package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcwa implements zzikg {
    private final zzcvx zza;

    private zzcwa(zzcvx zzcvxVar) {
        this.zza = zzcvxVar;
    }

    public static zzcwa zzc(zzcvx zzcvxVar) {
        return new zzcwa(zzcvxVar);
    }

    public static zzdeg zzd(zzcvx zzcvxVar) {
        return zzcvxVar.zza();
    }

    public final zzdeg zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
