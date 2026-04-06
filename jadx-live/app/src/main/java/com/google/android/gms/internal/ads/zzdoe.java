package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdoe {

    @Nullable
    private zzbkp zza;

    public zzdoe(zzdnp zzdnpVar) {
        this.zza = zzdnpVar;
    }

    @Nullable
    public final synchronized zzbkp zza() {
        return this.zza;
    }

    public final synchronized void zzb(@Nullable zzbkp zzbkpVar) {
        this.zza = zzbkpVar;
    }
}
