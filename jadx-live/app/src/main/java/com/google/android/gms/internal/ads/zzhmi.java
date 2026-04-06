package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhmi {
    public static final zzhmi zza = new zzhmi("SHA1");
    public static final zzhmi zzb = new zzhmi("SHA224");
    public static final zzhmi zzc = new zzhmi("SHA256");
    public static final zzhmi zzd = new zzhmi("SHA384");
    public static final zzhmi zze = new zzhmi("SHA512");
    private final String zzf;

    private zzhmi(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
