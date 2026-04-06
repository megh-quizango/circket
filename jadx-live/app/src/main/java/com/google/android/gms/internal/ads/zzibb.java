package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzibb {
    static final zzibb zza = new zzibb(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc;
    private static volatile zzibb zzd;
    private final Map zze;

    public zzibb() {
        this.zze = new HashMap();
    }

    public static zzibb zza() {
        int i10 = zziaa.zza;
        return zza;
    }

    public static zzibb zzb() {
        zzibb zzibbVar = zzd;
        if (zzibbVar != null) {
            return zzibbVar;
        }
        synchronized (zzibb.class) {
            try {
                zzibb zzibbVar2 = zzd;
                if (zzibbVar2 != null) {
                    return zzibbVar2;
                }
                int i10 = zziaa.zza;
                zzibb zzibbVarZzb = zzibj.zzb(zzibb.class);
                zzd = zzibbVarZzb;
                return zzibbVarZzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzibp zzc(zzidc zzidcVar, int i10) {
        return (zzibp) this.zze.get(new zziba(zzidcVar, i10));
    }

    public zzibb(boolean z10) {
        this.zze = Collections.EMPTY_MAP;
    }
}
