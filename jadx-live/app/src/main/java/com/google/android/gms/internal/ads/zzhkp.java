package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhkp {
    private final Map zza = new HashMap();

    public final zzhkp zza(zzhye zzhyeVar, Object obj) throws GeneralSecurityException {
        List list;
        if (zzhyeVar.zzd() != 0 && zzhyeVar.zzd() != 5) {
            throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
        }
        Map map = this.zza;
        if (map.containsKey(zzhyeVar)) {
            list = (List) map.get(zzhyeVar);
        } else {
            ArrayList arrayList = new ArrayList();
            map.put(zzhyeVar, arrayList);
            list = arrayList;
        }
        list.add(obj);
        return this;
    }

    public final zzhkr zzb() {
        return new zzhkr(this.zza, null);
    }
}
