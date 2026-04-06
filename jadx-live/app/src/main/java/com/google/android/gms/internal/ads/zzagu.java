package com.google.android.gms.internal.ads;

import androidx.media3.extractor.avi.AviExtractor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzagu implements zzagq {
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzagu(int i10, int i11, int i12, int i13) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
    }

    public static zzagu zzb(zzer zzerVar) {
        int iZzC = zzerVar.zzC();
        zzerVar.zzk(8);
        int iZzC2 = zzerVar.zzC();
        int iZzC3 = zzerVar.zzC();
        zzerVar.zzk(4);
        int iZzC4 = zzerVar.zzC();
        zzerVar.zzk(12);
        return new zzagu(iZzC, iZzC2, iZzC3, iZzC4);
    }

    @Override // com.google.android.gms.internal.ads.zzagq
    public final int zza() {
        return AviExtractor.FOURCC_avih;
    }
}
