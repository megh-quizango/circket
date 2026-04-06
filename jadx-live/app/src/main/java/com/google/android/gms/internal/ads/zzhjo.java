package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhjo extends zzhaz {
    private final zzhlb zza;

    public zzhjo(zzhlb zzhlbVar, zzhbt zzhbtVar) throws GeneralSecurityException {
        zze(zzhlbVar, zzhbtVar);
        this.zza = zzhlbVar;
    }

    private static void zze(zzhlb zzhlbVar, zzhbt zzhbtVar) throws GeneralSecurityException {
        int i10 = zzhjm.zzb[zzhlbVar.zzc().ordinal()];
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    public final zzhbp zza() {
        zzhlb zzhlbVar = this.zza;
        return new zzhjn(zzhlbVar.zzg(), zzhlbVar.zzd(), null);
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    public final Integer zzb() {
        return this.zza.zze();
    }

    public final zzhlb zzc(zzhbt zzhbtVar) throws GeneralSecurityException {
        zzhlb zzhlbVar = this.zza;
        zze(zzhlbVar, zzhbtVar);
        return zzhlbVar;
    }

    public final zzhye zzd() throws GeneralSecurityException {
        zzhlb zzhlbVar = this.zza;
        if (zzhlbVar.zzd().equals(zzhqy.RAW)) {
            return zzhye.zza(new byte[0]);
        }
        if (zzhlbVar.zzd().equals(zzhqy.TINK)) {
            return zzhkh.zzb(zzhlbVar.zze().intValue());
        }
        if (zzhlbVar.zzd().equals(zzhqy.LEGACY) || zzhlbVar.zzd().equals(zzhqy.CRUNCHY)) {
            return zzhkh.zza(zzhlbVar.zze().intValue());
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }
}
