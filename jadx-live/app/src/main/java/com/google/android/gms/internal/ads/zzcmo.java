package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcmo implements zzikg {
    private final zzikp zza;
    private final zzikp zzb;

    private zzcmo(zzcmc zzcmcVar, zzikp zzikpVar, zzikp zzikpVar2) {
        this.zza = zzikpVar;
        this.zzb = zzikpVar2;
    }

    public static zzcmo zza(zzcmc zzcmcVar, zzikp zzikpVar, zzikp zzikpVar2) {
        return new zzcmo(zzcmcVar, zzikpVar, zzikpVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzdD)).booleanValue() ? new zzazh((zzazc) this.zzb.zzb()) : new zzazh((zzazc) this.zza.zzb());
    }
}
