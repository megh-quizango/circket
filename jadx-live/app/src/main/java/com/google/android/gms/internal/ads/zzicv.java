package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzicv {
    private final zzicu zza;

    private zzicv(zzies zziesVar, Object obj, zzies zziesVar2, Object obj2) {
        this.zza = new zzicu(zziesVar, "", zziesVar2, obj2);
    }

    public static zzicv zza(zzies zziesVar, Object obj, zzies zziesVar2, Object obj2) {
        return new zzicv(zziesVar, "", zziesVar2, obj2);
    }

    public static void zzb(zziaw zziawVar, zzicu zzicuVar, Object obj, Object obj2) throws IOException {
        zzibg.zzf(zziawVar, zzicuVar.zza, 1, obj);
        zzibg.zzf(zziawVar, zzicuVar.zzc, 2, obj2);
    }

    public static int zzc(zzicu zzicuVar, Object obj, Object obj2) {
        return zzibg.zzh(zzicuVar.zza, 1, obj) + zzibg.zzh(zzicuVar.zzc, 2, obj2);
    }

    public final int zzd(int i10, Object obj, Object obj2) {
        zzicu zzicuVar = this.zza;
        int iZzA = zziaw.zzA(i10 << 3);
        int iZzc = zzc(zzicuVar, obj, obj2);
        return com.google.android.gms.ads.internal.client.a.b(iZzc, iZzc, iZzA);
    }

    public final zzicu zze() {
        return this.zza;
    }
}
