package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzcon implements zzegd {
    private final zzcnp zza;
    private final zzcom zzb;
    private zzeek zzc;

    public /* synthetic */ zzcon(zzcnp zzcnpVar, zzcom zzcomVar, byte[] bArr) {
        this.zza = zzcnpVar;
        this.zzb = zzcomVar;
    }

    @Override // com.google.android.gms.internal.ads.zzegd
    public final zzege zza() {
        zziko.zzc(this.zzc, zzeek.class);
        return new zzcoo(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzegd
    public final /* bridge */ /* synthetic */ zzegd zzb(zzeek zzeekVar) {
        this.zzc = zzeekVar;
        return this;
    }
}
