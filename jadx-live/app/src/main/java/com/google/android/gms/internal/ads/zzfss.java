package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzfss extends TimerTask {
    final /* synthetic */ zzfsu zza;
    final /* synthetic */ Timer zzb;
    final /* synthetic */ zzfsv zzc;

    public zzfss(zzfsv zzfsvVar, zzfsu zzfsuVar, Timer timer) {
        this.zza = zzfsuVar;
        this.zzb = timer;
        Objects.requireNonNull(zzfsvVar);
        this.zzc = zzfsvVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.zzc.zze();
        this.zza.zza(true);
        this.zzb.cancel();
    }
}
