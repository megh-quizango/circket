package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzdrt implements zzgqt {
    static final /* synthetic */ zzdrt zza = new zzdrt();

    private /* synthetic */ zzdrt() {
    }

    @Override // com.google.android.gms.internal.ads.zzgqt
    public final /* synthetic */ Object apply(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (zzdrr zzdrrVar : (List) obj) {
            if (zzdrrVar != null) {
                arrayList.add(zzdrrVar);
            }
        }
        return arrayList;
    }
}
