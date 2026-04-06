package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzesu implements zzfax {
    private final Clock zza;
    private final zzfjk zzb;
    private final long zzc;

    public zzesu(Clock clock, zzfjk zzfjkVar, long j10) {
        this.zza = clock;
        this.zzb = zzfjkVar;
        this.zzc = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final f0 zza() {
        return zzgzo.zza(new zzesv(this.zzb, this.zza.currentTimeMillis(), this.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final int zzb() {
        return 4;
    }
}
