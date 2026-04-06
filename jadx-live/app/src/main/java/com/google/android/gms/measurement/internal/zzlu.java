package com.google.android.gms.measurement.internal;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlu {

    @Nullable
    public final String zza;

    @Nullable
    public final String zzb;
    public final long zzc;
    boolean zzd;
    public final boolean zze;
    public final long zzf;

    public zzlu(@Nullable String str, @Nullable String str2, long j10, boolean z10, long j11) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j10;
        this.zzd = false;
        this.zze = z10;
        this.zzf = j11;
    }

    public zzlu(@Nullable String str, @Nullable String str2, long j10) {
        this(str, str2, j10, false, 0L);
    }
}
