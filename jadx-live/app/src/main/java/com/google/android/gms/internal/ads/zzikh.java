package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzikh implements zzikg, zzika {
    private static final zzikh zza = new zzikh(null);
    private final Object zzb;

    private zzikh(Object obj) {
        this.zzb = obj;
    }

    public static zzikg zza(Object obj) {
        zziko.zza(obj, "instance cannot be null");
        return new zzikh(obj);
    }

    public static zzikg zzc(Object obj) {
        return obj == null ? zza : new zzikh(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final Object zzb() {
        return this.zzb;
    }
}
