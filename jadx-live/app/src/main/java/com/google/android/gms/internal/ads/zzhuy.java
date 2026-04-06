package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzhuy implements zzhjh {
    static final /* synthetic */ zzhuy zza = new zzhuy();

    private /* synthetic */ zzhuy() {
    }

    @Override // com.google.android.gms.internal.ads.zzhjh
    public final /* synthetic */ zzhlg zza(zzhaz zzhazVar, zzhbt zzhbtVar) {
        zzhsk zzhskVar = (zzhsk) zzhazVar;
        return zzhlb.zza("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", zzhvd.zzm(zzhskVar).zzaM(), zzhqb.ASYMMETRIC_PUBLIC, zzhvd.zzh(zzhskVar.zzf().zzf()), zzhskVar.zzb());
    }
}
