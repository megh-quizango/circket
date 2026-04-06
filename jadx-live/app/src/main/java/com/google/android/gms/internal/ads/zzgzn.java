package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgzn {
    private final boolean zza;
    private final zzguf zzb;

    public /* synthetic */ zzgzn(boolean z10, zzguf zzgufVar, byte[] bArr) {
        this.zza = z10;
        this.zzb = zzgufVar;
    }

    public final f0 zza(Callable callable, Executor executor) {
        return new zzgzc(this.zzb, this.zza, executor, callable);
    }
}
