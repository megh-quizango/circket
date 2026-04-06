package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
public final class zzfvr {
    private final Context zza;
    private final Looper zzb;

    public zzfvr(@NonNull Context context, @NonNull Looper looper) {
        this.zza = context;
        this.zzb = looper;
    }

    public final void zza(@NonNull String str) {
        zzfwb zzfwbVarZza = zzfwd.zza();
        Context context = this.zza;
        zzfwbVarZza.zza(context.getPackageName());
        zzfwbVarZza.zzc(2);
        zzfvz zzfvzVarZza = zzfwa.zza();
        zzfvzVarZza.zza(str);
        zzfvzVarZza.zzb(2);
        zzfwbVarZza.zzb(zzfvzVarZza);
        new zzfvs(context, this.zzb, (zzfwd) zzfwbVarZza.zzbu()).zza();
    }
}
