package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgau implements zzikg {
    private final zzikp zza;

    private zzgau(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzgau zza(zzikp zzikpVar) {
        return new zzgau(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        File dir = ((Context) this.zza.zzb()).getDir("yqzdkcache", 0);
        zziko.zzb(dir);
        return dir;
    }
}
