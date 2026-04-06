package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcww implements zzikg {
    private final zzcwv zza;

    private zzcww(zzcwv zzcwvVar) {
        this.zza = zzcwvVar;
    }

    public static zzcww zzc(zzcwv zzcwvVar) {
        return new zzcww(zzcwvVar);
    }

    public static zzfir zzd(zzcwv zzcwvVar) {
        zzfir zzfirVarZzb = zzcwvVar.zzb();
        zziko.zzb(zzfirVarZzb);
        return zzfirVarZzb;
    }

    public final zzfir zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
