package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcuk implements zzikg {
    private final zzcue zza;
    private final zzikp zzb;

    private zzcuk(zzcue zzcueVar, zzikp zzikpVar) {
        this.zza = zzcueVar;
        this.zzb = zzikpVar;
    }

    public static zzcuk zzc(zzcue zzcueVar, zzikp zzikpVar) {
        return new zzcuk(zzcueVar, zzikpVar);
    }

    public static zzctx zzd(zzcue zzcueVar, Object obj) {
        return (zzcua) obj;
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzctx zzb() {
        return ((zzcub) this.zzb).zzb();
    }
}
