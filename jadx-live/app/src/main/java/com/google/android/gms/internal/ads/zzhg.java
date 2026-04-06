package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhg implements zzha {
    private final Context zza;
    private final zzha zzb;

    public zzhg(Context context) {
        zzhi zzhiVar = new zzhi();
        this.zza = context.getApplicationContext();
        this.zzb = zzhiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public final /* bridge */ /* synthetic */ zzhb zza() {
        return new zzhh(this.zza, this.zzb.zza());
    }
}
