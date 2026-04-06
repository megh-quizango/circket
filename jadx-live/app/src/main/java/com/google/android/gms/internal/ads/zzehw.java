package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzehw implements zzikg {
    private final zzikp zza;
    private final zzikp zzb;

    private zzehw(zzikp zzikpVar, zzikp zzikpVar2) {
        this.zza = zzikpVar;
        this.zzb = zzikpVar2;
    }

    public static zzehw zzc(zzikp zzikpVar, zzikp zzikpVar2) {
        return new zzehw(zzikpVar, zzikpVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzehv zzb() {
        return new zzehv(((zzeho) this.zza).zzb(), ((zzcmd) this.zzb).zzb());
    }
}
