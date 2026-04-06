package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfln {
    private final HashMap zza = new HashMap();

    public final zzflm zza(zzfld zzfldVar, Context context, zzfkv zzfkvVar, zzfls zzflsVar) {
        HashMap map = this.zza;
        zzflm zzflmVar = (zzflm) map.get(zzfldVar);
        if (zzflmVar != null) {
            return zzflmVar;
        }
        zzfla zzflaVar = new zzfla(zzflg.zza(zzfldVar, context));
        zzflm zzflmVar2 = new zzflm(zzflaVar, new zzflv(zzflaVar, zzfkvVar, zzflsVar));
        map.put(zzfldVar, zzflmVar2);
        return zzflmVar2;
    }
}
