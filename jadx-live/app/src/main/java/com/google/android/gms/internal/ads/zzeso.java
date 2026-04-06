package com.google.android.gms.internal.ads;

import androidx.media3.extractor.metadata.icy.IcyHeaders;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeso implements zzfav {
    private final boolean zza;

    public zzeso(boolean z10) {
        this.zza = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzfav
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        ((zzdah) obj).zza.putString("adid_p", true != this.zza ? "0" : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
    }
}
