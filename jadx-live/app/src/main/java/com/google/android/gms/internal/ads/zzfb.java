package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfb extends IllegalStateException {
    public final int zza;
    public final int zzb;

    public zzfb(int i10, int i11) {
        super(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? com.google.android.gms.ads.internal.client.a.j(new StringBuilder(String.valueOf(i11).length() + 31), "Player stuck suppressed for ", i11, " ms") : com.google.android.gms.ads.internal.client.a.j(new StringBuilder(String.valueOf(i11).length() + 43), "Player stuck playing without ending for ", i11, " ms") : com.google.android.gms.ads.internal.client.a.j(new StringBuilder(String.valueOf(i11).length() + 45), "Player stuck playing with no progress for ", i11, " ms") : com.google.android.gms.ads.internal.client.a.j(new StringBuilder(String.valueOf(i11).length() + 47), "Player stuck buffering with no progress for ", i11, " ms") : com.google.android.gms.ads.internal.client.a.j(new StringBuilder(String.valueOf(i11).length() + 46), "Player stuck buffering and not loading for ", i11, " ms"));
        this.zza = i10;
        this.zzb = i11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzfb.class == obj.getClass()) {
            zzfb zzfbVar = (zzfb) obj;
            if (this.zza == zzfbVar.zza && this.zzb == zzfbVar.zzb) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza + 527) * 31) + this.zzb;
    }
}
