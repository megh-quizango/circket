package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzevi {
    public final f0 zza;
    private final long zzb;
    private final Clock zzc;

    public zzevi(f0 f0Var, long j10, Clock clock) {
        this.zza = f0Var;
        this.zzc = clock;
        this.zzb = clock.elapsedRealtime() + j10;
    }

    public final boolean zza() {
        return this.zzb < this.zzc.elapsedRealtime();
    }
}
