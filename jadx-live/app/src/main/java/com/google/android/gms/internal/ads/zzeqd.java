package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeqd {
    private final zzdlu zza;

    public zzeqd(zzdlu zzdluVar) {
        this.zza = zzdluVar;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfjc zzfjcVar, zzfir zzfirVar, View view, zzepz zzepzVar) {
        zzeqb zzeqbVar = new zzeqb(this, new zzeqa(this, zzfirVar));
        zzdko zzdkoVarZzd = this.zza.zzd(new zzcwv(zzfjcVar, zzfirVar, null), zzeqbVar);
        zzepzVar.zzd(new zzeqc(this, zzdkoVarZzd));
        return zzdkoVarZzd.zzh();
    }
}
