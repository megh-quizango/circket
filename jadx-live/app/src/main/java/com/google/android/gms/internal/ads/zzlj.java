package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface zzlj {
    default void zza(zzpq zzpqVar) {
        throw new IllegalStateException("onPrepared not implemented");
    }

    default void zzb(zzli zzliVar, zzyn zzynVar, zzaac[] zzaacVarArr) {
        throw new IllegalStateException("onTracksSelected not implemented");
    }

    default void zzc(zzpq zzpqVar) {
        throw new IllegalStateException("onStopped not implemented");
    }

    default void zzd(zzpq zzpqVar) {
        throw new IllegalStateException("onReleased not implemented");
    }

    zzaan zze(zzpq zzpqVar);

    default long zzf(zzpq zzpqVar) {
        throw new IllegalStateException("getBackBufferDurationUs not implemented");
    }

    default boolean zzg(zzpq zzpqVar) {
        throw new IllegalStateException("retainBackBufferFromKeyframe not implemented");
    }

    default boolean zzh(zzli zzliVar) {
        long j10 = zzliVar.zzd;
        throw null;
    }

    default boolean zzi(zzli zzliVar) {
        zzbf zzbfVar = zzliVar.zzb;
        throw null;
    }

    default boolean zzj(zzpq zzpqVar, zzbf zzbfVar, zzwk zzwkVar, long j10) {
        zzee.zzc("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }
}
