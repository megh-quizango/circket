package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.view.Surface;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface zzbb {
    long zzA();

    void zzB(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f);

    void zzC(@Nullable Surface surface);

    boolean zza();

    void zzb(long j10);

    Looper zzd();

    void zze(zzaz zzazVar);

    void zzf(zzaz zzazVar);

    void zzg();

    int zzh();

    int zzi();

    void zzj(boolean z10);

    boolean zzk();

    int zzl();

    boolean zzm();

    zzav zzn();

    void zzo();

    zzbn zzp();

    zzbf zzq();

    int zzr();

    int zzs();

    long zzt();

    long zzu();

    long zzv();

    long zzw();

    boolean zzx();

    int zzy();

    int zzz();
}
