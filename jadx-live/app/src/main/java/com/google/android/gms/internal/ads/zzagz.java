package com.google.android.gms.internal.ads;

import androidx.media3.extractor.avi.AviExtractor;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzagz implements zzagq {
    public final String zza;

    private zzagz(String str) {
        this.zza = str;
    }

    public static zzagz zzb(zzer zzerVar) {
        return new zzagz(zzerVar.zzK(zzerVar.zzd(), StandardCharsets.UTF_8));
    }

    @Override // com.google.android.gms.internal.ads.zzagq
    public final int zza() {
        return AviExtractor.FOURCC_strn;
    }
}
