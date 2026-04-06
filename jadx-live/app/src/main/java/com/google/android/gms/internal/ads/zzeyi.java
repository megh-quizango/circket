package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeyi implements zzfax {
    private final Context zza;
    private final Intent zzb;

    public zzeyi(Context context, Intent intent) {
        this.zza = context;
        this.zzb = intent;
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final f0 zza() {
        com.google.android.gms.ads.internal.util.zze.zza("HsdpMigrationSignal.produce");
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzom)).booleanValue()) {
            return zzgzo.zza(new zzeyj(null));
        }
        boolean z10 = false;
        try {
            if (this.zzb.resolveActivity(this.zza.getPackageManager()) != null) {
                com.google.android.gms.ads.internal.util.zze.zza("HSDP intent is supported");
                z10 = true;
            }
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "HsdpMigrationSignal.isHsdpMigrationSupported");
        }
        return zzgzo.zza(new zzeyj(Boolean.valueOf(z10)));
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final int zzb() {
        return 60;
    }
}
