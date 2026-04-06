package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcrz implements zzdbi {
    private final zzfiu zza;
    private final zzfjc zzb;
    private final zzfqg zzc;
    private final zzfqk zzd;

    public zzcrz(zzfjc zzfjcVar, zzfqk zzfqkVar, zzfqg zzfqgVar) {
        this.zzb = zzfjcVar;
        this.zzd = zzfqkVar;
        this.zzc = zzfqgVar;
        this.zza = zzfjcVar.zzb.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzdbi
    public final void zzdI(com.google.android.gms.ads.internal.client.zze zzeVar) {
        List list = this.zza.zza;
        this.zzd.zza(this.zzc.zza(this.zzb, null, list), null);
    }
}
