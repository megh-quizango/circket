package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdba {
    @Nullable
    public static final zzcce zza(Context context, VersionInfoParcel versionInfoParcel, zzfir zzfirVar, zzcca zzccaVar) {
        zzccb zzccbVar = zzfirVar.zzA;
        if (zzccbVar == null) {
            return null;
        }
        zzfiw zzfiwVar = zzfirVar.zzs;
        return new zzcbz(context, versionInfoParcel, zzccbVar, zzfiwVar != null ? zzfiwVar.zzb : null, zzccaVar);
    }
}
