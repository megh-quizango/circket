package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzhdh implements zzhjb {
    static final /* synthetic */ zzhdh zza = new zzhdh();

    private /* synthetic */ zzhdh() {
    }

    @Override // com.google.android.gms.internal.ads.zzhjb
    public final /* synthetic */ zzhaz zza(zzhbp zzhbpVar, Integer num) throws GeneralSecurityException {
        zzhdm zzhdmVar = (zzhdm) zzhbpVar;
        int i10 = zzhdj.zza;
        if (zzhdmVar.zzc() == 24) {
            throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
        }
        zzhde zzhdeVar = new zzhde(null);
        zzhdeVar.zza(zzhdmVar);
        zzhdeVar.zzc(num);
        zzhdeVar.zzb(zzhyg.zzb(zzhdmVar.zzc()));
        return zzhdeVar.zzd();
    }
}
