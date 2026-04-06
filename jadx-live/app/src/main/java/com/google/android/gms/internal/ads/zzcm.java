package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcm {
    public static final zzcm zza = new zzcm(0);
    public final long zzb;

    public zzcm(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) long j10) {
        zzgrc.zza(j10 >= 0);
        this.zzb = j10;
    }
}
