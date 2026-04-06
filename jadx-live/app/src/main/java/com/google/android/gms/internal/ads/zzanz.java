package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzanz implements Comparator {
    static final /* synthetic */ zzanz zza = new zzanz();

    private /* synthetic */ zzanz() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return Long.compare(((zzanq) obj).zzb, ((zzanq) obj2).zzb);
    }
}
