package com.google.android.gms.internal.ads;

import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbjt {
    public static final zzbio zza = zzbio.zza("gads:trustless_token_for_decagon:enabled", true);
    public static final zzbio zzb;

    static {
        zzbio.zza("gads:invalidate_token_at_refresh_start", true);
        zzbio.zza("gms:expose_token_for_gma:enabled", true);
        zzbio.zza("gads:referesh_rate_limit", false);
        zzb = zzbio.zzb("gads:timeout_for_trustless_token:millis", ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        zzbio.zza("gads:token_anonymization:enabled", true);
        zzbio.zzb("gads:cached_token:ttl_millis", 10800000L);
    }
}
