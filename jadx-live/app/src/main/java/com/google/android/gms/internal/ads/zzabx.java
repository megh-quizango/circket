package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzabx implements zzado {
    final /* synthetic */ zzacc zza;

    public zzabx(zzacc zzaccVar) {
        Objects.requireNonNull(zzaccVar);
        this.zza = zzaccVar;
    }

    @Override // com.google.android.gms.internal.ads.zzado
    public final void zza() {
        zzmk zzmkVarZzaY = this.zza.zzaY();
        if (zzmkVarZzaY != null) {
            zzmkVarZzaY.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzado
    public final void zzb() {
        zzacc zzaccVar = this.zza;
        if (zzaccVar.zzbk() != null) {
            zzaccVar.zzbj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzado
    public final void zzc() {
        zzacc zzaccVar = this.zza;
        if (zzaccVar.zzbk() != null) {
            zzaccVar.zzaw(0, 1);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzado
    public final void zzd(zzbv zzbvVar) {
    }
}
