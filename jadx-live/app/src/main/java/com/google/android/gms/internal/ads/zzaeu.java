package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface zzaeu {
    boolean zza(zzaev zzaevVar) throws IOException;

    default List zzb() {
        return zzguf.zzi();
    }

    void zzc(zzaex zzaexVar);

    int zzd(zzaev zzaevVar, zzafv zzafvVar) throws IOException;

    void zze(long j10, long j11);

    void zzf();

    default zzaeu zzg() {
        return this;
    }
}
