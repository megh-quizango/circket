package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzczo implements zzikg {
    private final zzikp zza;

    private zzczo(zzczm zzczmVar, zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzczo zza(zzczm zzczmVar, zzikp zzikpVar) {
        return new zzczo(zzczmVar, zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdje((zzcyq) this.zza.zzb(), zzcei.zzg);
    }
}
