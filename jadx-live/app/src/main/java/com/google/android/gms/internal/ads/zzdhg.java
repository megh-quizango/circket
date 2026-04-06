package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdhg implements zzikg {
    private final zzdhf zza;
    private final zzikp zzb;

    private zzdhg(zzdhf zzdhfVar, zzikp zzikpVar) {
        this.zza = zzdhfVar;
        this.zzb = zzikpVar;
    }

    public static zzdhg zza(zzdhf zzdhfVar, zzikp zzikpVar) {
        return new zzdhg(zzdhfVar, zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdbh zzdbhVarZzp = this.zza.zzp(((zziks) this.zzb).zzb());
        zziko.zzb(zzdbhVarZzp);
        return zzdbhVarZzp;
    }
}
