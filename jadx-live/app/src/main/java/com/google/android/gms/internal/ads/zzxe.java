package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzxe extends zzafj {
    final /* synthetic */ zzxq zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzxe(zzxq zzxqVar, zzafy zzafyVar) {
        super(zzafyVar);
        Objects.requireNonNull(zzxqVar);
        this.zza = zzxqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafj, com.google.android.gms.internal.ads.zzafy
    public final long zza() {
        return this.zza.zzQ();
    }
}
