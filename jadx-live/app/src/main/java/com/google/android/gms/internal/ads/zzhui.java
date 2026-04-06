package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhui {
    public static final zzhui zza = new zzhui("SHA256");
    public static final zzhui zzb = new zzhui("SHA384");
    public static final zzhui zzc = new zzhui("SHA512");
    private final String zzd;

    private zzhui(String str) {
        this.zzd = str;
    }

    public final String toString() {
        return this.zzd;
    }
}
