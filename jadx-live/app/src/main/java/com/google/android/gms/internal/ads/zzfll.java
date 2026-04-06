package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfll implements zzflj {
    private final String zza;

    public zzfll(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzflj
    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof zzfll) {
            return this.zza.equals(((zzfll) obj).zza);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzflj
    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
