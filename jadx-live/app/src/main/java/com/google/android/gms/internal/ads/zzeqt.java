package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzeqt implements zzese {
    final /* synthetic */ zzequ zza;

    public zzeqt(zzequ zzequVar) {
        Objects.requireNonNull(zzequVar);
        this.zza = zzequVar;
    }

    @Override // com.google.android.gms.internal.ads.zzese
    public final void zza() {
        zzequ zzequVar = this.zza;
        synchronized (zzequVar) {
            zzequVar.zzN(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzese
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzequ zzequVar = this.zza;
        zzctx zzctxVar = (zzctx) obj;
        synchronized (zzequVar) {
            try {
                if (zzequVar.zzM() != null) {
                    if (zzctxVar.zzo() != null && zzequVar.zzM().zzo() != null) {
                        zzctxVar.zzo().zzb(zzequVar.zzM().zzo().zza());
                    }
                    zzequVar.zzM().zzd();
                }
                zzequVar.zzN(zzctxVar);
                zzequVar.zzM().zzj();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
