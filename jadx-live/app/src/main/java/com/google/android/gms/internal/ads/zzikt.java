package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzikt implements zzikp {
    private static final Object zza = new Object();
    private volatile zzikp zzb;
    private volatile Object zzc = zza;

    private zzikt(zzikp zzikpVar) {
        this.zzb = zzikpVar;
    }

    public static zzikp zza(zzikp zzikpVar) {
        return ((zzikpVar instanceof zzikt) || (zzikpVar instanceof zzikf)) ? zzikpVar : new zzikt(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final Object zzb() {
        Object obj = this.zzc;
        if (obj != zza) {
            return obj;
        }
        zzikp zzikpVar = this.zzb;
        if (zzikpVar == null) {
            return this.zzc;
        }
        Object objZzb = zzikpVar.zzb();
        this.zzc = objZzb;
        this.zzb = null;
        return objZzb;
    }
}
