package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhkb {
    private static final zzhkb zza = new zzhkb();
    private static final zzhka zzb = new zzhka(null);
    private final AtomicReference zzc = new AtomicReference();

    public static zzhkb zza() {
        return zza;
    }

    public final zzhjt zzb() {
        zzhjt zzhjtVar = (zzhjt) this.zzc.get();
        return zzhjtVar == null ? zzb : zzhjtVar;
    }
}
