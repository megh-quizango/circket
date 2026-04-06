package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzike implements zzikg {
    private zzikp zza;

    public static void zza(zzikp zzikpVar, zzikp zzikpVar2) {
        zzike zzikeVar = (zzike) zzikpVar;
        if (zzikeVar.zza != null) {
            throw new IllegalStateException();
        }
        zzikeVar.zza = zzikpVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final Object zzb() {
        zzikp zzikpVar = this.zza;
        if (zzikpVar != null) {
            return zzikpVar.zzb();
        }
        throw new IllegalStateException();
    }
}
