package com.google.android.gms.internal.ads;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzbnu implements zzboh {
    @Override // com.google.android.gms.internal.ads.zzboh
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcjl zzcjlVar = (zzcjl) obj;
        if (map.containsKey(TtmlNode.START)) {
            zzcjlVar.zzP().zzr();
        } else if (map.containsKey("stop")) {
            zzcjlVar.zzP().zzs();
        } else if (map.containsKey("cancel")) {
            zzcjlVar.zzP().zzt();
        }
    }
}
