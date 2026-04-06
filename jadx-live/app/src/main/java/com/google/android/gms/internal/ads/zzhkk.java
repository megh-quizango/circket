package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzhkk {
    private final zzhye zza;
    private final Class zzb;

    public /* synthetic */ zzhkk(zzhye zzhyeVar, Class cls, byte[] bArr) {
        this.zza = zzhyeVar;
        this.zzb = cls;
    }

    public static zzhkk zzd(zzhkj zzhkjVar, zzhye zzhyeVar, Class cls) {
        return new zzhki(zzhyeVar, cls, zzhkjVar);
    }

    public abstract zzhbp zza(zzhlg zzhlgVar) throws GeneralSecurityException;

    public final zzhye zzb() {
        return this.zza;
    }

    public final Class zzc() {
        return this.zzb;
    }
}
