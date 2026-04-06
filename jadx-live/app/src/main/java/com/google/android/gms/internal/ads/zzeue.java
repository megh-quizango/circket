package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeue implements zzfax {
    private final Executor zza;
    private final zzcdu zzb;

    public zzeue(Executor executor, zzcdu zzcduVar) {
        this.zza = executor;
        this.zzb = zzcduVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final f0 zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzdJ)).booleanValue()) {
            return zzgzo.zza(new zzeuf(null));
        }
        zzcdu zzcduVar = this.zzb;
        return zzgzo.zzk(zzcduVar.zzq(), zzeud.zza, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final int zzb() {
        return 10;
    }
}
