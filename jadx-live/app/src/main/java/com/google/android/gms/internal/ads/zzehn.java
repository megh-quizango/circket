package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzehn {
    private final zzehj zza;
    private final zzgzy zzb;

    public zzehn(zzehj zzehjVar, zzgzy zzgzyVar) {
        this.zza = zzehjVar;
        this.zzb = zzgzyVar;
    }

    public final void zza(zzfmu zzfmuVar) {
        final zzehj zzehjVar = this.zza;
        Objects.requireNonNull(zzehjVar);
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzehm
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzehjVar.getWritableDatabase();
            }
        };
        zzgzy zzgzyVar = this.zzb;
        zzgzo.zzr(zzgzyVar.submit(callable), new zzehl(this, zzfmuVar), zzgzyVar);
    }
}
