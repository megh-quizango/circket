package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfdh implements zzikg {
    private final zzfdc zza;

    private zzfdh(zzfdc zzfdcVar) {
        this.zza = zzfdcVar;
    }

    public static zzfdh zzc(zzfdc zzfdcVar) {
        return new zzfdh(zzfdcVar);
    }

    public static String zzd(zzfdc zzfdcVar) {
        String strZze = zzfdcVar.zze();
        zziko.zzb(strZze);
        return strZze;
    }

    public final String zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
