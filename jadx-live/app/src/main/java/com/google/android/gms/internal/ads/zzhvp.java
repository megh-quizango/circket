package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhvp implements zzhbr {
    private zzhvp(zzhbr zzhbrVar, byte[] bArr, byte[] bArr2) {
    }

    public static zzhbr zzb(zzhjo zzhjoVar) throws GeneralSecurityException {
        zzhlb zzhlbVarZzc = zzhjoVar.zzc(zzhax.zza());
        return new zzhvp((zzhbr) zzhjc.zza().zzc(zzhlbVarZzc.zzg(), zzhbr.class).zza(zzhlbVarZzc.zzb()), zzhvq.zzc(zzhlbVarZzc), zzhvq.zzd(zzhlbVarZzc));
    }

    @Override // com.google.android.gms.internal.ads.zzhbr
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
