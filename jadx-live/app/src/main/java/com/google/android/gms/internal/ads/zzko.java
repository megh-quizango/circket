package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzko implements zzlr {
    private final Object zza;
    private zzbf zzb;

    public zzko(Object obj, zzwf zzwfVar) {
        this.zza = obj;
        this.zzb = zzwfVar.zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final Object zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzlr
    public final zzbf zzb() {
        return this.zzb;
    }

    public final void zzc(zzbf zzbfVar) {
        this.zzb = zzbfVar;
    }
}
