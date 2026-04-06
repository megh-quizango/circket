package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbbe extends zzbby {
    private final zzbal zzh;

    public zzbbe(zzbak zzbakVar, String str, String str2, zzawg zzawgVar, int i10, int i11, zzbal zzbalVar) {
        super(zzbakVar, "uAqKAtpzCVdzsQfO3VsjAegcR1bzJIPV7WnBpdLTTlepVA45FMcx2CHHUDw9JuIC", "/PvocKqER/fglRgbozHO01MU+uyxr0WG8/b5JQrvhOY=", zzawgVar, i10, 85);
        this.zzh = zzbalVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbby
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        Method method = this.zze;
        zzbal zzbalVar = this.zzh;
        long[] jArr = (long[]) method.invoke(null, Long.valueOf(zzbalVar.zzf()), Long.valueOf(zzbalVar.zzg()), Long.valueOf(zzbalVar.zzi()), Long.valueOf(zzbalVar.zzh()));
        zzawg zzawgVar = this.zzd;
        synchronized (zzawgVar) {
            zzawgVar.zzY(jArr[0]);
            zzawgVar.zzZ(jArr[1]);
        }
    }
}
