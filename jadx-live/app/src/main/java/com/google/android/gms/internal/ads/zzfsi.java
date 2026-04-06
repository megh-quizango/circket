package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfsi {
    private boolean zza;

    public final boolean zza() {
        return this.zza;
    }

    public final void zzb(Context context) {
        zzfuh.zzb(context, "Application Context cannot be null");
        if (this.zza) {
            return;
        }
        this.zza = true;
        zzftp.zza().zzb(context);
        zzftg.zza().zzd(context);
        zzfuc.zza(context);
        zzfud.zza(context);
        zzfug.zza(context);
        zzftm.zza().zzc(context);
        zzftf.zza().zzc(context);
        zzftr.zza().zzb(context);
    }
}
