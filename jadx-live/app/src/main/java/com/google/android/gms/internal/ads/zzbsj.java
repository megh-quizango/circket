package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzbsj implements zzcer {
    final /* synthetic */ zzbsk zza;

    public zzbsj(zzbsk zzbskVar) {
        Objects.requireNonNull(zzbskVar);
        this.zza = zzbskVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcer
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        final zzbrg zzbrgVar = (zzbrg) obj;
        zzcei.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbsi
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                com.google.android.gms.ads.internal.util.zze.zza("maybeDestroy > Destroying engine.");
                zzbrg zzbrgVar2 = zzbrgVar;
                zzbrgVar2.zzn("/result", zzbog.zzo);
                zzbrgVar2.zzj();
            }
        });
    }
}
