package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzhcz implements zzhjb {
    static final /* synthetic */ zzhcz zza = new zzhcz();

    private /* synthetic */ zzhcz() {
    }

    @Override // com.google.android.gms.internal.ads.zzhjb
    public final /* synthetic */ zzhaz zza(zzhbp zzhbpVar, Integer num) throws GeneralSecurityException {
        zzhdd zzhddVar = (zzhdd) zzhbpVar;
        int i10 = zzhda.zza;
        if (zzhddVar.zzc() == 24) {
            throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
        }
        zzhcw zzhcwVar = new zzhcw(null);
        zzhcwVar.zza(zzhddVar);
        zzhcwVar.zzc(num);
        zzhcwVar.zzb(zzhyg.zzb(zzhddVar.zzc()));
        return zzhcwVar.zzd();
    }
}
