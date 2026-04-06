package com.google.android.gms.internal.measurement;

import o3.a0;
import o3.d0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrn implements a0 {
    private static final zzrn zza = new zzrn();
    private final a0 zzb = new d0(new zzrp());

    public static boolean zza() {
        zza.get().zza();
        return true;
    }

    public static boolean zzb() {
        return zza.get().zzb();
    }

    @Override // o3.a0
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzro get() {
        return (zzro) this.zzb.get();
    }
}
