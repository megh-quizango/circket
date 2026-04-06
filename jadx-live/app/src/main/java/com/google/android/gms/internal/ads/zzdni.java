package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdni implements zzikg {
    private final zzdnd zza;

    private zzdni(zzdnd zzdndVar) {
        this.zza = zzdndVar;
    }

    public static zzdni zzc(zzdnd zzdndVar) {
        return new zzdni(zzdndVar);
    }

    public static zzdtk zzd(zzdnd zzdndVar) {
        zzdtk zzdtkVarZzd = zzdndVar.zzd();
        zziko.zzb(zzdtkVarZzd);
        return zzdtkVarZzd;
    }

    public final zzdtk zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
