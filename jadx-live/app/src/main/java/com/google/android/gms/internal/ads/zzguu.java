package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzguu extends zzgsd {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ zzgrd zzb;

    public zzguu(Iterator it, zzgrd zzgrdVar) {
        this.zza = it;
        this.zzb = zzgrdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgsd
    public final Object zza() {
        zzgrd zzgrdVar;
        Object next;
        do {
            Iterator it = this.zza;
            if (!it.hasNext()) {
                zzb();
                return null;
            }
            zzgrdVar = this.zzb;
            next = it.next();
        } while (!zzgrdVar.zza(next));
        return next;
    }
}
