package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzarp {
    private final Executor zza;

    public zzarp(Handler handler) {
        this.zza = new zzarn(this, handler);
    }

    public final void zza(zzary zzaryVar, zzase zzaseVar, Runnable runnable) {
        zzaryVar.zzp();
        zzaryVar.zzc("post-response");
        ((zzarn) this.zza).zza.post(new zzaro(zzaryVar, zzaseVar, runnable));
    }

    public final void zzb(zzary zzaryVar, zzash zzashVar) {
        zzaryVar.zzc("post-error");
        ((zzarn) this.zza).zza.post(new zzaro(zzaryVar, zzase.zzb(zzashVar), null));
    }
}
