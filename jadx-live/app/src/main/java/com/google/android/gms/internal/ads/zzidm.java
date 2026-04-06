package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzidm {
    private static final zzidm zza = new zzidm();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzidv zzb = new zzict();

    private zzidm() {
    }

    public static zzidm zza() {
        return zza;
    }

    public final zzidu zzb(Class cls) {
        zzice.zza(cls, "messageType");
        ConcurrentMap concurrentMap = this.zzc;
        zzidu zziduVarZza = (zzidu) concurrentMap.get(cls);
        if (zziduVarZza == null) {
            zziduVarZza = this.zzb.zza(cls);
            zzidu zziduVar = (zzidu) concurrentMap.putIfAbsent(cls, zziduVarZza);
            if (zziduVar != null) {
                return zziduVar;
            }
        }
        return zziduVarZza;
    }
}
