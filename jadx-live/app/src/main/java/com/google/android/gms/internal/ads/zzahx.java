package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzahx implements zzao {
    public final long zza;

    public zzahx(long j10) {
        this.zza = j10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzahx.class == obj.getClass() && this.zza == ((zzahx) obj).zza;
    }

    public final int hashCode() {
        return Long.hashCode(this.zza) + 527;
    }

    public final String toString() {
        long j10 = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(j10).length() + 38);
        sb.append("ThumbnailMetadata: presentationTimeUs=");
        sb.append(j10);
        return sb.toString();
    }
}
