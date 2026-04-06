package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeyu implements zzfav {
    public final zzfiq zza;

    public zzeyu(zzfiq zzfiqVar) {
        this.zza = zzfiqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfav
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        zzdah zzdahVar = (zzdah) obj;
        zzfiq zzfiqVar = this.zza;
        if (zzfiqVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzns)).booleanValue()) {
                return;
            }
            Bundle bundle = zzdahVar.zza;
            bundle.putBoolean("render_in_browser", zzfiqVar.zzb());
            bundle.putBoolean("disable_ml", zzfiqVar.zzc());
        }
    }
}
