package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzcff implements Runnable {
    final /* synthetic */ zzcfi zza;

    public zzcff(zzcfi zzcfiVar) {
        Objects.requireNonNull(zzcfiVar);
        this.zza = zzcfiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcfi zzcfiVar = this.zza;
        if (zzcfiVar.zzt() != null) {
            if (!zzcfiVar.zzu()) {
                zzcfiVar.zzt().zzk();
                zzcfiVar.zzv(true);
            }
            zzcfiVar.zzt().zzc();
        }
    }
}
