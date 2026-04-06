package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzhi {
    private static final zzhi zza = new zzhi();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzhm zzb = new zzgs();

    private zzhi() {
    }

    public static zzhi zza() {
        return zza;
    }

    public final zzhl zzb(Class cls) {
        byte[] bArr = zzga.zzb;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentMap concurrentMap = this.zzc;
        zzhl zzhlVarZza = (zzhl) concurrentMap.get(cls);
        if (zzhlVarZza == null) {
            zzhlVarZza = this.zzb.zza(cls);
            zzhl zzhlVar = (zzhl) concurrentMap.putIfAbsent(cls, zzhlVarZza);
            if (zzhlVar != null) {
                return zzhlVar;
            }
        }
        return zzhlVarZza;
    }
}
