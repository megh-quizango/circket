package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhei {
    public static final /* synthetic */ int zza = 0;
    private static final zzhba zzb = zzhjl.zze("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zzhas.class, zzhqb.SYMMETRIC, zzhqv.zze());
    private static final zzhjb zzc = zzheh.zza;
    private static final zzhku zzd = zzhku.zzd(zzheg.zza, zzher.class, zzhas.class);

    public static void zza(boolean z10) throws GeneralSecurityException {
        if (!zzhid.zza(1)) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        int i10 = zzhfa.zza;
        zzhfa.zza(zzhkg.zza());
        zzhjx.zza().zzb(zzc, zzhev.class);
        zzhkd.zza().zzb(zzd);
        zzhjc.zza().zzb(zzb, true);
    }
}
