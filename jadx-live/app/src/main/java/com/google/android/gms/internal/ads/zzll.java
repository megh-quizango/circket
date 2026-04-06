package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzll {
    public final long zza;
    public final float zzb;
    public final long zzc;

    public /* synthetic */ zzll(zzlk zzlkVar, byte[] bArr) {
        this.zza = zzlkVar.zze();
        this.zzb = zzlkVar.zzf();
        this.zzc = zzlkVar.zzg();
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzll)) {
            return false;
        }
        zzll zzllVar = (zzll) obj;
        return this.zza == zzllVar.zza && this.zzb == zzllVar.zzb && this.zzc == zzllVar.zzc;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Float.valueOf(this.zzb), Long.valueOf(this.zzc));
    }

    public final zzlk zza() {
        return new zzlk(this, null);
    }
}
