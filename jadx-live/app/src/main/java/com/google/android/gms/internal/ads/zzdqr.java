package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdqr implements zzikg {
    private final zzikp zza;

    private zzdqr(zzdql zzdqlVar, zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzdqr zza(zzdql zzdqlVar, zzikp zzikpVar) {
        return new zzdqr(zzdqlVar, zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzgup.zzi(new zzdje((zzdqj) this.zza.zzb(), zzcei.zzg));
    }
}
