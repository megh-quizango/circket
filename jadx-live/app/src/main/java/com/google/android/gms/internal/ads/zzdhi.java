package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdhi implements zzikg {
    private final zzdhf zza;

    private zzdhi(zzdhf zzdhfVar) {
        this.zza = zzdhfVar;
    }

    public static zzdhi zza(zzdhf zzdhfVar) {
        return new zzdhi(zzdhfVar);
    }

    public static Set zzc(zzdhf zzdhfVar) {
        Set set = Collections.EMPTY_SET;
        zziko.zzb(set);
        return set;
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzc(this.zza);
    }
}
