package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class zzcue {
    private final zzcwd zza;
    private final View zzb;
    private final zzfis zzc;

    @Nullable
    private final zzcjl zzd;

    public zzcue(View view, @Nullable zzcjl zzcjlVar, zzcwd zzcwdVar, zzfis zzfisVar) {
        this.zzb = view;
        this.zzd = zzcjlVar;
        this.zza = zzcwdVar;
        this.zzc = zzfisVar;
    }

    @Nullable
    public final zzcjl zza() {
        return this.zzd;
    }

    public final View zzb() {
        return this.zzb;
    }

    public final zzcwd zzc() {
        return this.zza;
    }

    public final zzfis zzd() {
        return this.zzc;
    }

    public zzdcr zze(Set set) {
        return new zzdcr(set);
    }
}
