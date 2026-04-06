package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcwx implements zzikg {
    private final zzcwv zza;

    private zzcwx(zzcwv zzcwvVar) {
        this.zza = zzcwvVar;
    }

    public static zzcwx zzc(zzcwv zzcwvVar) {
        return new zzcwx(zzcwvVar);
    }

    public final String zza() {
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return this.zza.zzd();
    }
}
