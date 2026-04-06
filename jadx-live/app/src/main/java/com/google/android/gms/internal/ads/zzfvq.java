package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
public final class zzfvq {
    public static zzfwv zza(Context context, int i10, zzbch zzbchVar, String str, String str2, String str3, zzfvh zzfvhVar) {
        return new zzfvp(context, 1, zzbchVar, str, str2, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, zzfvhVar).zza(50000);
    }
}
