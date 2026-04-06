package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzakv {
    public final zzalc zza;
    public final zzalf zzb;
    public final zzagh zzc;

    @Nullable
    public final zzagi zzd;
    public int zze;

    @Nullable
    public zzv zzf;

    public zzakv(zzalc zzalcVar, zzalf zzalfVar, zzagh zzaghVar) {
        this.zza = zzalcVar;
        this.zzb = zzalfVar;
        this.zzc = zzaghVar;
        this.zzd = MimeTypes.AUDIO_TRUEHD.equals(zzalcVar.zzg.zzo) ? new zzagi() : null;
    }
}
