package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.core.content.ContextCompat;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzesn implements zzfax {
    private final Context zza;

    public zzesn(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final f0 zza() {
        return zzgzo.zza(new zzeso(ContextCompat.checkSelfPermission(this.zza, "com.google.android.gms.permission.AD_ID") == 0));
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final int zzb() {
        return 2;
    }
}
