package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcuu implements zzikg {
    private final zzikp zza;

    private zzcuu(zzcue zzcueVar, zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzcuu zza(zzcue zzcueVar, zzikp zzikpVar) {
        return new zzcuu(zzcueVar, zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        final zzdeg zzdegVarZza = ((zzcwa) this.zza).zza();
        return new zzdje(new zzdgc() { // from class: com.google.android.gms.internal.ads.zzcuc
            @Override // com.google.android.gms.internal.ads.zzdgc
            public final /* synthetic */ void zza() {
                zzdegVarZza.zzc();
            }
        }, zzcei.zzg);
    }
}
