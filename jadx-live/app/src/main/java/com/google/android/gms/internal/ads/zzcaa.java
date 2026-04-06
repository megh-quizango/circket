package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzcaa {
    public final long zza;
    public final zzbzy zzb;

    public zzcaa(zzcab zzcabVar, zzbzy zzbzyVar) {
        Objects.requireNonNull(zzcabVar);
        this.zza = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
        this.zzb = zzbzyVar;
    }
}
