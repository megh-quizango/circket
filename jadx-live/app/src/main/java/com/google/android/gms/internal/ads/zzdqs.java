package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdqs implements zzikg {
    private final zzdql zza;

    private zzdqs(zzdql zzdqlVar) {
        this.zza = zzdqlVar;
    }

    public static zzdqs zzc(zzdql zzdqlVar) {
        return new zzdqs(zzdqlVar);
    }

    @Nullable
    public final zzbui zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zza();
    }
}
