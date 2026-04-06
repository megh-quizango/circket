package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhct {
    public static final zzhct zza = new zzhct("SHA1");
    public static final zzhct zzb = new zzhct("SHA224");
    public static final zzhct zzc = new zzhct("SHA256");
    public static final zzhct zzd = new zzhct("SHA384");
    public static final zzhct zze = new zzhct("SHA512");
    private final String zzf;

    private zzhct(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
