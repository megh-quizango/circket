package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzevr implements zzfax {
    private final zzgzy zza;
    private final zzdvu zzb;
    private final String zzc;
    private final zzfjk zzd;

    public zzevr(zzgzy zzgzyVar, zzdvu zzdvuVar, zzfjk zzfjkVar, String str) {
        this.zza = zzgzyVar;
        this.zzb = zzdvuVar;
        this.zzd = zzfjkVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final f0 zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzevq
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final int zzb() {
        return 17;
    }

    public final /* synthetic */ zzevs zzc() {
        zzfjk zzfjkVar = this.zzd;
        zzdvu zzdvuVar = this.zzb;
        return new zzevs(zzdvuVar.zzb(zzfjkVar.zzg, this.zzc), zzdvuVar.zzc());
    }
}
