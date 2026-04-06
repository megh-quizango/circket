package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhyn extends zzhyl {
    private final zzhzc zza = new zzhzc(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof zzhyn) && ((zzhyn) obj).zza.equals(this.zza);
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zza(String str, zzhyl zzhylVar) {
        this.zza.put(str, zzhylVar);
    }

    public final Set zzb() {
        return this.zza.entrySet();
    }

    public final boolean zzc(String str) {
        return this.zza.containsKey(str);
    }

    public final zzhyl zzh(String str) {
        return (zzhyl) this.zza.get(str);
    }
}
