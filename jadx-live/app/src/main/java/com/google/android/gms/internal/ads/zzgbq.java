package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzgbq implements zzikp {
    final /* synthetic */ zzgbr zza;

    public zzgbq(zzgbr zzgbrVar) {
        Objects.requireNonNull(zzgbrVar);
        this.zza = zzgbrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgbr zzgbrVar = this.zza;
        return new zzgbu(zzgbrVar.zzb(), zzgbrVar.zzc(), null);
    }
}
