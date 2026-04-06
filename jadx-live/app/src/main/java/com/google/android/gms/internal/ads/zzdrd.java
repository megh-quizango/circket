package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzdrd implements zzgzl {
    final /* synthetic */ zzcen zza;

    public zzdrd(zzdrp zzdrpVar, zzcen zzcenVar) {
        this.zza = zzcenVar;
        Objects.requireNonNull(zzdrpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl
    public final void zza(Throwable th) {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to load media data due to video view load failure.");
        this.zza.zzd(th);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcjl zzcjlVar = (zzcjl) obj;
        if (zzcjlVar == null) {
            this.zza.zzd(new zzenv(1, "Missing webview from video view future."));
            return;
        }
        final zzcen zzcenVar = this.zza;
        zzcjlVar.zzab("/video", new zzchd(new zzchc() { // from class: com.google.android.gms.internal.ads.zzdrc
            @Override // com.google.android.gms.internal.ads.zzchc
            public final /* synthetic */ void zza(String str) {
                Bundle bundle = new Bundle();
                bundle.putString("mediaUrl", str);
                zzcenVar.zzc(bundle);
            }
        }));
        zzcjlVar.zzI();
    }
}
