package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdav implements zzikg {
    private final zzdao zza;

    private zzdav(zzdao zzdaoVar) {
        this.zza = zzdaoVar;
    }

    public static zzdav zzc(zzdao zzdaoVar) {
        return new zzdav(zzdaoVar);
    }

    @Nullable
    public final zzfjd zza() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzc();
    }
}
