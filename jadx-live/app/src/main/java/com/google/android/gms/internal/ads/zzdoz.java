package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdoz implements zzikg {
    private final zzdos zza;

    private zzdoz(zzdos zzdosVar) {
        this.zza = zzdosVar;
    }

    public static zzdoz zzc(zzdos zzdosVar) {
        return new zzdoz(zzdosVar);
    }

    public static zzdoh zzd(zzdos zzdosVar) {
        zzdoh zzdohVarZza = zzdosVar.zza();
        zziko.zzb(zzdohVarZza);
        return zzdohVarZza;
    }

    public final zzdoh zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
