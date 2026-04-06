package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdxz {
    private final zzdye zza;
    private final Executor zzb;
    private final Map zzc;

    public zzdxz(zzdye zzdyeVar, Executor executor) {
        this.zza = zzdyeVar;
        this.zzc = zzdyeVar.zza();
        this.zzb = executor;
    }

    public final zzdxy zza() {
        zzdxy zzdxyVar = new zzdxy(this);
        zzdxyVar.zzl();
        return zzdxyVar;
    }

    public final void zzb() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zznb)).booleanValue()) {
            zzdxy zzdxyVarZza = zza();
            zzdxyVarZza.zzc("action", "pecr");
            zzdxyVarZza.zzd();
        }
    }

    public final /* synthetic */ zzdye zzc() {
        return this.zza;
    }

    public final /* synthetic */ Executor zzd() {
        return this.zzb;
    }

    public final /* synthetic */ Map zze() {
        return this.zzc;
    }
}
