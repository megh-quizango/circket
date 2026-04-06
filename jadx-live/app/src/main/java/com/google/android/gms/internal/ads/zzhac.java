package com.google.android.gms.internal.ads;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzhac extends zzgzj implements zzgzx {
    private final ScheduledFuture zza;

    public zzhac(f0 f0Var, ScheduledFuture scheduledFuture) {
        super(f0Var);
        this.zza = scheduledFuture;
    }

    @Override // com.google.android.gms.internal.ads.zzgzi, java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        boolean zCancel = zza().cancel(z10);
        if (zCancel) {
            this.zza.cancel(z10);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.zza.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.zza.getDelay(timeUnit);
    }
}
