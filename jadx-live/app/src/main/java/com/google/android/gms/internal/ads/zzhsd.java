package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhsd {
    public static final zzhsd zza = new zzhsd("SHA256");
    public static final zzhsd zzb = new zzhsd("SHA384");
    public static final zzhsd zzc = new zzhsd("SHA512");
    private final String zzd;

    private zzhsd(String str) {
        this.zzd = str;
    }

    public final String toString() {
        return this.zzd;
    }
}
