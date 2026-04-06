package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzfew implements zzese {
    final /* synthetic */ zzfez zza;

    public zzfew(zzfez zzfezVar) {
        Objects.requireNonNull(zzfezVar);
        this.zza = zzfezVar;
    }

    @Override // com.google.android.gms.internal.ads.zzese
    public final void zza() {
        zzfez zzfezVar = this.zza;
        synchronized (zzfezVar) {
            zzfezVar.zza = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzese
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzctr zzctrVar = (zzctr) obj;
        zzfez zzfezVar = this.zza;
        synchronized (zzfezVar) {
            try {
                zzctr zzctrVar2 = zzfezVar.zza;
                if (zzctrVar2 != null) {
                    zzctrVar2.zzd();
                }
                zzfezVar.zza = zzctrVar;
                zzctrVar.zza(zzfezVar);
                zzfezVar.zzN().zzs(new zzcts(zzctrVar, zzfezVar, zzfezVar.zzN(), zzfezVar.zzO()));
                zzctrVar.zzj();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
