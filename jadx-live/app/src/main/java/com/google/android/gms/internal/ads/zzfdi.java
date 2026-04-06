package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfdi implements zzikg {
    private final zzfdc zza;

    private zzfdi(zzfdc zzfdcVar) {
        this.zza = zzfdcVar;
    }

    public static zzfdi zzc(zzfdc zzfdcVar) {
        return new zzfdi(zzfdcVar);
    }

    public static int zzd(zzfdc zzfdcVar) {
        return zzfdcVar.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Integer zzb() {
        return Integer.valueOf(this.zza.zzi());
    }
}
