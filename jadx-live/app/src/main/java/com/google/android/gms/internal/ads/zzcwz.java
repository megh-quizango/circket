package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcwz implements zzikg {
    private final zzcwv zza;

    private zzcwz(zzcwv zzcwvVar) {
        this.zza = zzcwvVar;
    }

    public static zzcwz zzc(zzcwv zzcwvVar) {
        return new zzcwz(zzcwvVar);
    }

    public static zzfjc zzd(zzcwv zzcwvVar) {
        zzfjc zzfjcVarZza = zzcwvVar.zza();
        zziko.zzb(zzfjcVarZza);
        return zzfjcVarZza;
    }

    public final zzfjc zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
