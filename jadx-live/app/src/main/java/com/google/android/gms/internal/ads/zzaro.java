package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzaro implements Runnable {
    private final zzary zza;
    private final zzase zzb;
    private final Runnable zzc;

    public zzaro(zzary zzaryVar, zzase zzaseVar, Runnable runnable) {
        this.zza = zzaryVar;
        this.zzb = zzaseVar;
        this.zzc = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzary zzaryVar = this.zza;
        zzaryVar.zzl();
        zzase zzaseVar = this.zzb;
        if (zzaseVar.zzc()) {
            zzaryVar.zzs(zzaseVar.zza);
        } else {
            zzaryVar.zzt(zzaseVar.zzc);
        }
        if (zzaseVar.zzd) {
            zzaryVar.zzc("intermediate-response");
        } else {
            zzaryVar.zzd("done");
        }
        Runnable runnable = this.zzc;
        if (runnable != null) {
            runnable.run();
        }
    }
}
