package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfmi implements zzikg {
    public static zzfmi zza() {
        return zzfmh.zza;
    }

    public static zzgzy zzc() {
        zzgzy zzgzyVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzgJ)).booleanValue()) {
            zzgzyVar = zzcei.zzc;
        } else {
            zzgzyVar = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzgI)).booleanValue() ? zzcei.zza : zzcei.zzf;
        }
        zziko.zzb(zzgzyVar);
        return zzgzyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzc();
    }
}
