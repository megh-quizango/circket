package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdnk implements zzikg {
    private final zzdnd zza;

    private zzdnk(zzdnd zzdndVar) {
        this.zza = zzdndVar;
    }

    public static zzdnk zza(zzdnd zzdndVar) {
        return new zzdnk(zzdndVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zza();
    }
}
