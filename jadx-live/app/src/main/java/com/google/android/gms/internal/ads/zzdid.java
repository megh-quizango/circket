package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdid implements zzikg {
    private final zzdhf zza;

    private zzdid(zzdhf zzdhfVar) {
        this.zza = zzdhfVar;
    }

    public static zzdid zzc(zzdhf zzdhfVar) {
        return new zzdid(zzdhfVar);
    }

    @Nullable
    public final zzfgg zza() {
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzo();
    }
}
