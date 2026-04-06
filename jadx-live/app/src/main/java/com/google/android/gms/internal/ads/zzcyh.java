package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcyh implements zzdha, zzdct {
    private final Clock zza;
    private final zzcyj zzb;
    private final zzfjk zzc;
    private final String zzd;

    public zzcyh(Clock clock, zzcyj zzcyjVar, zzfjk zzfjkVar, String str) {
        this.zza = clock;
        this.zzb = zzcyjVar;
        this.zzc = zzfjkVar;
        this.zzd = str;
    }

    @Override // com.google.android.gms.internal.ads.zzdha
    public final void zza() {
        this.zzb.zzd(this.zzd, this.zza.elapsedRealtime());
    }

    @Override // com.google.android.gms.internal.ads.zzdct
    public final void zzg() {
        Clock clock = this.zza;
        this.zzb.zze(this.zzc.zzg, this.zzd, clock.elapsedRealtime());
    }
}
