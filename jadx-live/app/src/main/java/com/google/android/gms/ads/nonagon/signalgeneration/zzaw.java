package com.google.android.gms.ads.nonagon.signalgeneration;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzdkb;
import com.google.android.gms.internal.ads.zzgzl;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzaw implements zzgzl {
    final /* synthetic */ zzdkb zza;

    public zzaw(zzdkb zzdkbVar) {
        this.zza = zzdkbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgzl
    public final void zza(Throwable th) {
        this.zza.zzb(th.getMessage());
    }

    @Override // com.google.android.gms.internal.ads.zzgzl
    public final /* synthetic */ void zzb(@Nullable Object obj) {
        this.zza.zza((zzbj) obj);
    }
}
