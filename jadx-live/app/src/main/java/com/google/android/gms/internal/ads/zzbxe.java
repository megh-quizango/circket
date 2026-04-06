package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxe extends zzbly {
    final /* synthetic */ zzbxf zza;

    public /* synthetic */ zzbxe(zzbxf zzbxfVar, byte[] bArr) {
        Objects.requireNonNull(zzbxfVar);
        this.zza = zzbxfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzblz
    public final void zze(zzblm zzblmVar) {
        zzbxf zzbxfVar = this.zza;
        zzbxfVar.zzd().onCustomFormatAdLoaded(zzbxfVar.zzc(zzblmVar));
    }
}
