package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcuq implements zzikg {
    private final zzcue zza;
    private final zzikp zzb;

    private zzcuq(zzcue zzcueVar, zzikp zzikpVar) {
        this.zza = zzcueVar;
        this.zzb = zzikpVar;
    }

    public static zzcuq zza(zzcue zzcueVar, zzikp zzikpVar) {
        return new zzcuq(zzcueVar, zzikpVar);
    }

    public static zzdje zzc(zzcue zzcueVar, zzcvs zzcvsVar) {
        return new zzdje(zzcvsVar, zzcei.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc(this.zza, (zzcvs) this.zzb.zzb());
    }
}
