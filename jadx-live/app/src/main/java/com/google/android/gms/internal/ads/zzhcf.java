package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhcf {
    public static final /* synthetic */ int zza = 0;
    private static final zzhix zzb = zzb();

    public static zzhaw zza() throws GeneralSecurityException {
        if (zzhie.zza()) {
            throw new GeneralSecurityException("Cannot use non-FIPS-compliant AeadConfigurationV1 in FIPS mode");
        }
        return zzb;
    }

    private static zzhix zzb() {
        try {
            zzhkv zzhkvVarZza = zzhky.zza();
            zzhcl.zzd(zzhkvVarZza);
            zzhkvVarZza.zza(zzhku.zzd(zzhcd.zza, zzhcn.class, zzhas.class));
            zzhkvVarZza.zza(zzhku.zzd(zzhcb.zza, zzhdf.class, zzhas.class));
            zzhkvVarZza.zza(zzhku.zzd(zzhcc.zza, zzhdo.class, zzhas.class));
            zzhkvVarZza.zza(zzhku.zzd(zzhca.zza, zzhcx.class, zzhas.class));
            zzhkvVarZza.zza(zzhku.zzd(zzhbz.zza, zzhdw.class, zzhas.class));
            zzhkvVarZza.zza(zzhku.zzd(zzhby.zza, zzhfr.class, zzhas.class));
            zzhkvVarZza.zza(zzhku.zzd(zzhce.zza, zzhfl.class, zzhas.class));
            return zzhix.zzb(zzhkvVarZza.zzc());
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
