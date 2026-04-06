package com.google.android.gms.internal.consent_sdk;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzrx {
    private static final zzrx zza = new zzrx();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzsb zzb = new zzrh();

    private zzrx() {
    }

    public static zzrx zza() {
        return zza;
    }

    public final zzsa zzb(Class cls) {
        byte[] bArr = zzqs.zzb;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentMap concurrentMap = this.zzc;
        zzsa zzsaVarZza = (zzsa) concurrentMap.get(cls);
        if (zzsaVarZza == null) {
            zzsaVarZza = this.zzb.zza(cls);
            zzsa zzsaVar = (zzsa) concurrentMap.putIfAbsent(cls, zzsaVarZza);
            if (zzsaVar != null) {
                return zzsaVar;
            }
        }
        return zzsaVarZza;
    }
}
