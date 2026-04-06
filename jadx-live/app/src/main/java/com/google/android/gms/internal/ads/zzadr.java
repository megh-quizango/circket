package com.google.android.gms.internal.ads;

import android.view.Surface;
import androidx.annotation.FloatRange;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface zzadr {
    void zza();

    void zzb();

    void zzc(zzado zzadoVar, Executor executor);

    boolean zzd(zzv zzvVar) throws zzadq;

    boolean zze();

    void zzf();

    void zzg(boolean z10);

    boolean zzh(boolean z10);

    void zzi();

    boolean zzj();

    Surface zzk();

    void zzl(zzacp zzacpVar);

    void zzm(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fromInclusive = false) float f);

    void zzn(List list);

    void zzo(long j10);

    void zzp(Surface surface, zzes zzesVar);

    void zzq();

    void zzr(int i10);

    void zzs(int i10, zzv zzvVar, long j10, int i11, List list);

    void zzt();

    boolean zzu(long j10, zzadp zzadpVar);

    void zzv(long j10, long j11) throws zzadq;

    void zzw(boolean z10);

    void zzx();
}
