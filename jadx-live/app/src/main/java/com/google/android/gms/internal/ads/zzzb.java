package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzzb implements Comparator {
    static final /* synthetic */ zzzb zza = new zzzb();

    private /* synthetic */ zzzb() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        List list = (List) obj2;
        List list2 = (List) obj;
        return zzgts.zzg().zza((zzzz) Collections.max(list2, zzzy.zza), (zzzz) Collections.max(list, zzzt.zza), zzzu.zza).zzb(list2.size(), list.size()).zza((zzzz) Collections.max(list2, zzzv.zza), (zzzz) Collections.max(list, zzzw.zza), zzzx.zza).zze();
    }
}
