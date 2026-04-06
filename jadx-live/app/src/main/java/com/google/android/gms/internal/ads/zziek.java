package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zziek extends zziel {
    public zziek(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zziel
    public final void zza(Object obj, long j10, byte b) {
        if (zziem.zzb) {
            zziem.zzF(obj, j10, b);
        } else {
            zziem.zzG(obj, j10, b);
        }
    }

    @Override // com.google.android.gms.internal.ads.zziel
    public final boolean zzb(Object obj, long j10) {
        return zziem.zzb ? zziem.zzw(obj, j10) : zziem.zzx(obj, j10);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zziem.zzy(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zziem.zzz(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z10' boolean)' in method call: com.google.android.gms.internal.ads.zziem.zzz(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.gms.internal.ads.zziem.zzy(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.ads.zziel
    public final void zzc(Object obj, long j10, boolean z10) {
        if (zziem.zzb) {
            zziem.zzy(obj, j10, z10);
        } else {
            zziem.zzz(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zziel
    public final float zzd(Object obj, long j10) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.ads.zziel
    public final void zze(Object obj, long j10, float f) {
        this.zza.putInt(obj, j10, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.ads.zziel
    public final double zzf(Object obj, long j10) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.ads.zziel
    public final void zzg(Object obj, long j10, double d) {
        this.zza.putLong(obj, j10, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.ads.zziel
    public final byte zzh(long j10) {
        return Memory.peekByte(j10);
    }
}
