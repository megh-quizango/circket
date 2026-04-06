package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzesc {
    private final zzdor zza;
    private final zzerp zzb;
    private final zzdbi zzc;

    public zzesc(zzdor zzdorVar, zzdxz zzdxzVar) {
        this.zza = zzdorVar;
        final zzerp zzerpVar = new zzerp(zzdxzVar);
        this.zzb = zzerpVar;
        final zzbrb zzbrbVarZze = zzdorVar.zze();
        this.zzc = new zzdbi() { // from class: com.google.android.gms.internal.ads.zzesb
            @Override // com.google.android.gms.internal.ads.zzdbi
            public final /* synthetic */ void zzdI(com.google.android.gms.ads.internal.client.zze zzeVar) {
                zzerpVar.zzdI(zzeVar);
                zzbrb zzbrbVar = zzbrbVarZze;
                if (zzbrbVar != null) {
                    try {
                        zzbrbVar.zzg(zzeVar);
                    } catch (RemoteException e) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
                    }
                }
                if (zzbrbVar != null) {
                    try {
                        zzbrbVar.zzf(zzeVar.zza);
                    } catch (RemoteException e10) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e10);
                    }
                }
            }
        };
    }

    public final void zza(com.google.android.gms.ads.internal.client.zzbk zzbkVar) {
        this.zzb.zzl(zzbkVar);
    }

    public final zzdml zzb() {
        return new zzdml(this.zza, this.zzb.zzi());
    }

    public final zzerp zzc() {
        return this.zzb;
    }

    public final zzdct zzd() {
        return this.zzb;
    }

    public final zzdbi zze() {
        return this.zzc;
    }
}
