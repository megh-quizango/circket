package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface zzqc {
    void zza();

    void zzb();

    boolean zzc(ByteBuffer byteBuffer, int i10, long j10) throws zzqb;

    void zzd();

    void zze();

    void zzf(float f);

    boolean zzg();

    int zzh();

    int zzi();

    long zzj();

    long zzk();

    boolean zzl();

    void zzm(zzqa zzqaVar);

    default void zzn(zzpq zzpqVar) {
    }

    void zzo(@Nullable AudioDeviceInfo audioDeviceInfo);
}
