package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzcmj;
import com.google.android.gms.internal.ads.zzikg;
import com.google.android.gms.internal.ads.zzikp;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzca implements zzikg {
    private final zzikp zza;

    private zzca(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzca zza(zzikp zzikpVar) {
        return new zzca(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzbz(((zzcmj) this.zza).zza());
    }
}
