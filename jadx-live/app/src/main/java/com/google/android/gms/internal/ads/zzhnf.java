package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhnf implements zzhlx {
    public zzhnf(zzhlp zzhlpVar) {
    }

    public static zzhlx zza(zzhlp zzhlpVar) throws GeneralSecurityException {
        if (!zzhid.zza(1)) {
            throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
        }
        Provider providerZza = zzhih.zza();
        if (providerZza != null) {
            try {
                return zzhne.zza(zzhlpVar, providerZza);
            } catch (GeneralSecurityException unused) {
            }
        }
        return new zzhnf(zzhlpVar);
    }
}
