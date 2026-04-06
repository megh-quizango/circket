package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzhjw implements zzhjb {
    static final /* synthetic */ zzhjw zza = new zzhjw();

    private /* synthetic */ zzhjw() {
    }

    @Override // com.google.android.gms.internal.ads.zzhjb
    public final /* synthetic */ zzhaz zza(zzhbp zzhbpVar, Integer num) throws GeneralSecurityException {
        int i10 = zzhjx.zza;
        zzhqf zzhqfVarZzc = ((zzhjp) zzhbpVar).zzb().zzc();
        zzhba zzhbaVarZzd = zzhjc.zza().zzd(zzhqfVarZzc.zza());
        if (!zzhjc.zza().zze(zzhqfVarZzc.zza())) {
            throw new GeneralSecurityException("Creating new keys is not allowed.");
        }
        zzhqc zzhqcVarZzd = zzhbaVarZzd.zzd(zzhqfVarZzc.zzb());
        return new zzhjo(zzhlb.zza(zzhqcVarZzd.zza(), zzhqcVarZzd.zzb(), zzhqcVarZzd.zzc(), zzhqfVarZzc.zzc(), num), zzhax.zza());
    }
}
