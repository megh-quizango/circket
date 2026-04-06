package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzhji {
    private final Class zza;
    private final Class zzb;

    public /* synthetic */ zzhji(Class cls, Class cls2, byte[] bArr) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public static zzhji zzd(zzhjh zzhjhVar, Class cls, Class cls2) {
        return new zzhjg(cls, cls2, zzhjhVar);
    }

    public abstract zzhlg zza(zzhaz zzhazVar, zzhbt zzhbtVar) throws GeneralSecurityException;

    public final Class zzb() {
        return this.zza;
    }

    public final Class zzc() {
        return this.zzb;
    }
}
