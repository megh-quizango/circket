package com.google.android.gms.internal.ads;

import androidx.core.view.ViewCompat;
import androidx.media3.container.MdtaMetadataEntry;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzati {
    public static long zza(ByteBuffer byteBuffer) {
        long j10 = byteBuffer.getInt();
        return j10 < 0 ? j10 + 4294967296L : j10;
    }

    public static int zzb(ByteBuffer byteBuffer) {
        return (zzc(byteBuffer.get()) << 8) + zzc(byteBuffer.get());
    }

    public static int zzc(byte b) {
        return b < 0 ? b + MdtaMetadataEntry.AUXILIARY_TRACKS_SAMPLES_NOT_INTERLEAVED : b;
    }

    public static long zzd(ByteBuffer byteBuffer) {
        long jZza = zza(byteBuffer) << 32;
        if (jZza >= 0) {
            return zza(byteBuffer) + jZza;
        }
        throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
    }

    public static double zze(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        int i10 = bArr[0] << 24;
        int i11 = bArr[1] << 16;
        int i12 = bArr[2] << 8;
        return ((double) ((((i10 & ViewCompat.MEASURED_STATE_MASK) | (i11 & 16711680)) | (65280 & i12)) | (bArr[3] & 255))) / 65536.0d;
    }

    public static double zzf(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        int i10 = bArr[0] << 24;
        int i11 = bArr[1] << 16;
        int i12 = bArr[2] << 8;
        return ((double) ((((i10 & ViewCompat.MEASURED_STATE_MASK) | (i11 & 16711680)) | (65280 & i12)) | (bArr[3] & 255))) / 1.073741824E9d;
    }
}
