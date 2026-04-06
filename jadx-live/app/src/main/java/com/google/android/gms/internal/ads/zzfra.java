package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfra {
    private final long zza;
    private final long zzb;
    private final Clock zzf;
    private long zzg;
    private long zzd = 5;
    private long zze = 0;
    private final Random zzh = new Random();
    private long zzc = 0;

    public zzfra(long j10, double d, long j11, double d10, Clock clock) {
        this.zza = j10;
        this.zzb = j11;
        this.zzf = clock;
        zza();
    }

    public final void zza() {
        this.zzg = this.zza;
        this.zzc = 0L;
        this.zze = 0L;
    }

    public final long zzb() {
        double d = this.zzg;
        double d10 = 0.2d * d;
        long j10 = (long) (d + d10);
        return ((long) (d - d10)) + ((long) (this.zzh.nextDouble() * ((j10 - r0) + 1)));
    }

    public final void zzc() {
        this.zze = this.zzf.currentTimeMillis() + zzb();
        double d = this.zzg;
        this.zzg = Math.min((long) (d + d), this.zzb);
        this.zzc++;
    }

    public final boolean zzd() {
        return this.zzf.currentTimeMillis() < this.zze;
    }

    public final boolean zze() {
        zzbgv zzbgvVar = zzbhe.zzJ;
        return ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbgvVar)).intValue() >= 0 && this.zzc > Math.max(this.zzd, (long) ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbgvVar)).intValue()) && this.zzg >= this.zzb;
    }

    public final synchronized void zzf(int i10) {
        Preconditions.checkArgument(i10 > 0);
        this.zzd = i10;
    }
}
