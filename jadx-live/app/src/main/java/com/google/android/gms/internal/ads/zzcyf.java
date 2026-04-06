package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcyf implements com.google.android.gms.ads.internal.client.zza {
    private final zzcyj zza;
    private final zzfjk zzb;

    public zzcyf(zzcyj zzcyjVar, zzfjk zzfjkVar) {
        this.zza = zzcyjVar;
        this.zzb = zzfjkVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        this.zza.zza(this.zzb.zzg);
    }
}
