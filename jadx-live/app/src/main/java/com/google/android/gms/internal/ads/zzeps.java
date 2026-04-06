package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzeps implements com.google.android.gms.ads.internal.zzg {
    final /* synthetic */ zzcen zza;
    final /* synthetic */ zzfjc zzb;
    final /* synthetic */ zzfir zzc;
    final /* synthetic */ zzepz zzd;
    final /* synthetic */ zzepu zze;

    public zzeps(zzepu zzepuVar, zzcen zzcenVar, zzfjc zzfjcVar, zzfir zzfirVar, zzepz zzepzVar) {
        this.zza = zzcenVar;
        this.zzb = zzfjcVar;
        this.zzc = zzfirVar;
        this.zzd = zzepzVar;
        Objects.requireNonNull(zzepuVar);
        this.zze = zzepuVar;
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zza(View view) {
        zzepz zzepzVar = this.zzd;
        this.zza.zzc(this.zze.zzd().zza(this.zzb, this.zzc, view, zzepzVar));
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzb() {
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzc() {
    }
}
