package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzzs {
    public final int zza;
    public final zzbg zzb;
    public final int zzc;
    public final zzv zzd;

    public zzzs(int i10, zzbg zzbgVar, int i11) {
        this.zza = i10;
        this.zzb = zzbgVar;
        this.zzc = i11;
        this.zzd = zzbgVar.zza(i11);
    }

    public abstract int zza();

    public abstract boolean zzc(zzzs zzzsVar);
}
