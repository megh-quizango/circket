package com.google.android.gms.internal.ads;

import androidx.media3.extractor.avi.AviExtractor;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzagv implements zzagq {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;

    private zzagv(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.zza = i10;
        this.zzb = i12;
        this.zzc = i13;
        this.zzd = i14;
        this.zze = i15;
        this.zzf = i16;
    }

    public static zzagv zzb(zzer zzerVar) {
        int iZzC = zzerVar.zzC();
        zzerVar.zzk(12);
        int iZzC2 = zzerVar.zzC();
        int iZzC3 = zzerVar.zzC();
        int iZzC4 = zzerVar.zzC();
        zzerVar.zzk(4);
        int iZzC5 = zzerVar.zzC();
        int iZzC6 = zzerVar.zzC();
        zzerVar.zzk(4);
        return new zzagv(iZzC, iZzC2, iZzC3, iZzC4, iZzC5, iZzC6, zzerVar.zzC());
    }

    @Override // com.google.android.gms.internal.ads.zzagq
    public final int zza() {
        return AviExtractor.FOURCC_strh;
    }

    public final int zzc() {
        int i10 = this.zza;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        zzee.zzc("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i10))));
        return -1;
    }

    public final long zzd() {
        return zzfj.zzt(this.zzd, ((long) this.zzb) * 1000000, this.zzc, RoundingMode.DOWN);
    }
}
