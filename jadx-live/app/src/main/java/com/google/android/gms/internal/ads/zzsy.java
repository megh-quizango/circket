package com.google.android.gms.internal.ads;

import androidx.media3.common.PlaybackException;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsy implements zzso {
    public zzsy(zzsx zzsxVar) {
    }

    public static int zza(int i10, int i11, int i12) {
        return zzgxz.zza(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    public static final int zzb(int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = 250000;
        if (i12 == 0) {
            int iZza = zza(250000, i14, i13);
            int iZza2 = zza(750000, i14, i13);
            String str = zzfj.zza;
            return Math.max(iZza, Math.min(i10 * 4, iZza2));
        }
        if (i12 == 1) {
            return zzgxz.zza((((long) zzc(i11)) * 50000000) / 1000000);
        }
        if (i11 == 5) {
            i16 = 500000;
        } else if (i11 == 8) {
            i16 = PlaybackException.CUSTOM_ERROR_CODE_BASE;
            i11 = 8;
        }
        return zzgxz.zza((((long) i16) * ((long) (i15 != -1 ? zzgxs.zzb(i15, 8, RoundingMode.CEILING) : zzc(i11)))) / 1000000);
    }

    private static int zzc(int i10) {
        int iZzf = zzaey.zzf(i10);
        zzgrc.zzi(iZzf != -2147483647);
        return iZzf;
    }
}
