package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdcw implements zzikg {
    private final zzikp zza;

    private zzdcw(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzdcw zzc(zzikp zzikpVar) {
        return new zzdcw(zzikpVar);
    }

    public static zzdcv zzd(Set set) {
        return new zzdcv(set);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdcv zzb() {
        return new zzdcv(((zziks) this.zza).zzb());
    }
}
