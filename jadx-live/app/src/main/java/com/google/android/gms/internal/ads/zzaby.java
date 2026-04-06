package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzaby implements zzadp {
    final /* synthetic */ zzuk zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzacc zzd;

    public zzaby(zzacc zzaccVar, zzuk zzukVar, int i10, long j10) {
        this.zza = zzukVar;
        this.zzb = i10;
        this.zzc = j10;
        Objects.requireNonNull(zzaccVar);
        this.zzd = zzaccVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadp
    public final void zza(long j10) {
        this.zzd.zzay(this.zza, this.zzb, this.zzc, j10);
    }

    @Override // com.google.android.gms.internal.ads.zzadp
    public final void zzb() {
        this.zzd.zzav(this.zza, this.zzb, this.zzc);
    }
}
