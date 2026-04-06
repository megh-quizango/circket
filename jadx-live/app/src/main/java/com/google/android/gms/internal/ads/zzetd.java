package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzetd implements zzfax {
    private final f0 zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    public zzetd(f0 f0Var, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = f0Var;
        this.zzb = executor;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final f0 zza() {
        f0 f0Var = this.zza;
        zzetc zzetcVar = zzetc.zza;
        Executor executor = this.zzb;
        f0 f0VarZzj = zzgzo.zzj(f0Var, zzetcVar, executor);
        if (((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zznV)).intValue() > 0) {
            f0VarZzj = zzgzo.zzi(f0VarZzj, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(r1)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzgzo.zzh(f0VarZzj, Throwable.class, zzetb.zza, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final int zzb() {
        return 6;
    }
}
