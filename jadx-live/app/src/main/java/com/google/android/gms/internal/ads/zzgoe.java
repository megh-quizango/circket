package com.google.android.gms.internal.ads;

import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgoe {
    private final zzgdh zza;
    private final zzgao zzb;

    public zzgoe(zzgao zzgaoVar, zzgdh zzgdhVar) {
        this.zza = zzgdhVar;
        this.zzb = zzgaoVar;
    }

    public final zzgoc zza(int i10) {
        return new zzgoc(i10, this.zzb, this.zza);
    }

    public final void zzb(int i10) {
        this.zza.zzb(i10 - 1, -1L, null, null);
    }

    public final void zzc(int i10, String str) {
        this.zza.zzb(i10 - 1, -1L, null, str);
    }

    public final void zzd(int i10, Throwable th) {
        this.zza.zzb(i10 - 1, -1L, th, null);
    }

    public final f0 zze(int i10, f0 f0Var) {
        zzgoc zzgocVarZza = zza(i10);
        zzgocVarZza.zza();
        zzgzo.zzr(f0Var, new zzgod(this, zzgocVarZza), zzhaf.zza());
        return f0Var;
    }

    public final void zzf(int i10, Runnable runnable) {
        try {
            zza(i10).zza();
            runnable.run();
        } finally {
        }
    }
}
