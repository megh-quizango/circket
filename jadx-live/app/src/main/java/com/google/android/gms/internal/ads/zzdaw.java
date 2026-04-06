package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdaw implements zzikg {
    private final zzdao zza;

    private zzdaw(zzdao zzdaoVar) {
        this.zza = zzdaoVar;
    }

    public static zzdaw zzc(zzdao zzdaoVar) {
        return new zzdaw(zzdaoVar);
    }

    public static zzfjk zzd(zzdao zzdaoVar) {
        zzfjk zzfjkVarZzb = zzdaoVar.zzb();
        zziko.zzb(zzfjkVarZzb);
        return zzfjkVarZzb;
    }

    public final zzfjk zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
