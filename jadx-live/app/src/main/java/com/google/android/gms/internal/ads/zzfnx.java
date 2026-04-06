package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfnx implements zzikg {
    private final zzikp zza;

    private zzfnx(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzfnx zzc(zzikp zzikpVar) {
        return new zzfnx(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfnt zzb() {
        return new zzfnt(((zziks) this.zza).zzb());
    }
}
