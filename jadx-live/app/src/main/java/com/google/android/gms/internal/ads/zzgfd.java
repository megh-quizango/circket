package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgfd implements zzikg {
    private final zzikp zza;

    private zzgfd(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzgfd zza(zzikp zzikpVar) {
        return new zzgfd(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        DisplayMetrics displayMetrics = ((Context) this.zza.zzb()).getResources().getDisplayMetrics();
        zziko.zzb(displayMetrics);
        return displayMetrics;
    }
}
