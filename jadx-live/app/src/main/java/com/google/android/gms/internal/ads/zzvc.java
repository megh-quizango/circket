package com.google.android.gms.internal.ads;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzvc implements zzvf {
    static final /* synthetic */ zzvc zza = new zzvc();

    private /* synthetic */ zzvc() {
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final /* synthetic */ int zza(Object obj) {
        int i10 = zzvg.zza;
        String str = ((zzun) obj).zza;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}
