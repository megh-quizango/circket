package com.google.android.gms.internal.ads;

import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzffm implements zzfls {
    private final zzfgj zza;

    public zzffm(zzfgj zzfgjVar) {
        this.zza = zzfgjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfls
    public final f0 zza(zzflt zzfltVar) {
        zzffp zzffpVar = (zzffp) zzfltVar;
        return ((zzffl) this.zza).zzb(zzffpVar.zzb, zzffpVar.zza, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfls
    public final void zzb(zzfli zzfliVar) {
        zzfliVar.zza = ((zzffl) this.zza).zza();
    }
}
