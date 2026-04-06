package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzyy implements Comparator {
    static final /* synthetic */ zzyy zza = new zzyy();

    private /* synthetic */ zzyy() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return ((zzyx) Collections.max((List) obj)).compareTo((zzyx) Collections.max((List) obj2));
    }
}
