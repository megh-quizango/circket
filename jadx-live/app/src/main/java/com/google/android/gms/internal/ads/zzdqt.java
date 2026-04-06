package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdqt implements zzikg {
    private final zzikp zza;
    private final zzikp zzb;

    private zzdqt(zzdql zzdqlVar, zzikp zzikpVar, zzikp zzikpVar2) {
        this.zza = zzikpVar;
        this.zzb = zzikpVar2;
    }

    public static zzdqt zza(zzdql zzdqlVar, zzikp zzikpVar, zzikp zzikpVar2) {
        return new zzdqt(zzdqlVar, zzikpVar, zzikpVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdje(((zzdtv) this.zza).zzb(), (Executor) this.zzb.zzb());
    }
}
