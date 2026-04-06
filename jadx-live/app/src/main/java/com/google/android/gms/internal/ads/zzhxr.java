package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhxr implements zzhnp {
    public static zzhnp zzb(zzhnn zzhnnVar) throws GeneralSecurityException {
        zzhnp zzhnpVarZzb = zzhnt.zzb(zzhnnVar);
        try {
            return new zzhxq(zzhnpVarZzb, zzhnu.zzb(zzhnnVar), null);
        } catch (GeneralSecurityException unused) {
            return zzhnpVarZzb;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhnp
    public final byte[] zza(byte[] bArr, int i10) throws GeneralSecurityException {
        throw null;
    }
}
