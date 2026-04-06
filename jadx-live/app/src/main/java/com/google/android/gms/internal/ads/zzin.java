package com.google.android.gms.internal.ads;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzin {
    public int zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    public int zzj;
    public long zzk;
    public int zzl;

    public final String toString() {
        int i10 = this.zza;
        int i11 = this.zzb;
        int i12 = this.zzc;
        int i13 = this.zzd;
        int i14 = this.zze;
        int i15 = this.zzf;
        int i16 = this.zzg;
        int i17 = this.zzh;
        int i18 = this.zzi;
        int i19 = this.zzj;
        long j10 = this.zzk;
        int i20 = this.zzl;
        String str = zzfj.zza;
        Locale locale = Locale.US;
        StringBuilder sbO = a5.a.o(i10, i11, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
        sbO.append(i12);
        sbO.append("\n skippedInputBuffers=");
        sbO.append(i13);
        sbO.append("\n renderedOutputBuffers=");
        sbO.append(i14);
        sbO.append("\n skippedOutputBuffers=");
        sbO.append(i15);
        sbO.append("\n droppedBuffers=");
        sbO.append(i16);
        sbO.append("\n droppedInputBuffers=");
        sbO.append(i17);
        sbO.append("\n maxConsecutiveDroppedBuffers=");
        sbO.append(i18);
        sbO.append("\n droppedToKeyframeEvents=");
        sbO.append(i19);
        sbO.append("\n totalVideoFrameProcessingOffsetUs=");
        sbO.append(j10);
        sbO.append("\n videoFrameProcessingOffsetCount=");
        sbO.append(i20);
        sbO.append("\n}");
        return sbO.toString();
    }

    public final synchronized void zza() {
    }
}
