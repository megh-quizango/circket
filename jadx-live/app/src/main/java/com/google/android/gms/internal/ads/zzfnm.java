package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzfnm {
    private static final f0 zza = zzgzo.zza(null);
    private final zzgzy zzb;
    private final ScheduledExecutorService zzc;
    private final zzfnn zzd;

    public zzfnm(zzgzy zzgzyVar, ScheduledExecutorService scheduledExecutorService, zzfnn zzfnnVar) {
        this.zzb = zzgzyVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfnnVar;
    }

    public final zzfnl zza(Object obj, f0 f0Var) {
        return new zzfnl(this, obj, null, f0Var, Collections.singletonList(f0Var), f0Var, null);
    }

    public final zzfnd zzb(Object obj, f0... f0VarArr) {
        return new zzfnd(this, obj, Arrays.asList(f0VarArr), null);
    }

    public abstract String zzc(Object obj);

    public final /* synthetic */ zzgzy zze() {
        return this.zzb;
    }

    public final /* synthetic */ ScheduledExecutorService zzf() {
        return this.zzc;
    }

    public final /* synthetic */ zzfnn zzg() {
        return this.zzd;
    }
}
