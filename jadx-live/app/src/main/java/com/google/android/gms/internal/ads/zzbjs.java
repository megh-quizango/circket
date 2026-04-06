package com.google.android.gms.internal.ads;

import androidx.work.WorkRequest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbjs {
    public static final zzbio zza;

    static {
        zzbio.zzb("gads:ad_loader:timeout_ms", 60000L);
        zza = zzbio.zzb("gads:rendering:timeout_ms", 60000L);
        zzbio.zzb("gads:resolve_future:default_timeout_ms", WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
    }
}
