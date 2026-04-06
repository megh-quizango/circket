package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class zzfvt implements zzfvw {
    private static final zzaxg zza;

    static {
        zzawg zzawgVarZzj = zzaxg.zzj();
        zzawgVarZzj.zzo(ExifInterface.LONGITUDE_EAST);
        zza = (zzaxg) zzawgVarZzj.zzbu();
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    public final zzaxg zza() {
        return zza;
    }
}
