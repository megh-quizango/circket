package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfsx {
    private final String zza;
    private final String zzb;

    private zzfsx(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    public static zzfsx zza(String str, String str2) {
        zzfuh.zzc(str, "Name is null or empty");
        zzfuh.zzc(str2, "Version is null or empty");
        return new zzfsx(str, str2);
    }

    public final String zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }
}
