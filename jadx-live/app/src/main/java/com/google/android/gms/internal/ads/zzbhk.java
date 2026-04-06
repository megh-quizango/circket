package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class zzbhk {
    public static final void zza(zzbhj zzbhjVar, @Nullable zzbhh zzbhhVar) {
        if (zzbhhVar.zzb() == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        }
        if (TextUtils.isEmpty(zzbhhVar.zzc())) {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        zzbhjVar.zza(zzbhhVar.zzb(), zzbhhVar.zzc(), zzbhhVar.zza(), zzbhhVar.zzd());
    }
}
