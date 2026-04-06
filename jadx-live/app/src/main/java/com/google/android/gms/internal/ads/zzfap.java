package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfap implements zzfax {
    private final boolean zza;

    public zzfap(@Nullable zzfgn zzfgnVar) {
        this.zza = zzfgnVar != null;
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final f0 zza() {
        return zzgzo.zza(new zzfao(this.zza, null));
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final int zzb() {
        return 36;
    }
}
