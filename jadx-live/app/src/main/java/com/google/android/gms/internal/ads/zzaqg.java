package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.ts.TsExtractor;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzaqg implements zzaqh {
    private static final int[] zza = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] zzb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, FacebookMediationAdapter.ERROR_NULL_CONTEXT, 118, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final zzaex zzc;
    private final zzagh zzd;
    private final zzaql zze;
    private final int zzf;
    private final byte[] zzg;
    private final zzer zzh;
    private final int zzi;
    private final zzv zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    public zzaqg(zzaex zzaexVar, zzagh zzaghVar, zzaql zzaqlVar) throws zzat {
        this.zzc = zzaexVar;
        this.zzd = zzaghVar;
        this.zze = zzaqlVar;
        int iMax = Math.max(1, zzaqlVar.zzc / 10);
        this.zzi = iMax;
        zzer zzerVar = new zzer(zzaqlVar.zzf);
        zzerVar.zzu();
        int iZzu = zzerVar.zzu();
        this.zzf = iZzu;
        int i10 = zzaqlVar.zzb;
        int i11 = zzaqlVar.zzd;
        int iB = androidx.compose.ui.graphics.vector.a.b(i11 - (i10 * 4), 8, zzaqlVar.zze * i10, 1);
        if (iZzu != iB) {
            throw zzat.zzb(androidx.compose.foundation.b.v(new StringBuilder(String.valueOf(iB).length() + 34 + String.valueOf(iZzu).length()), "Expected frames per block: ", iB, "; got: ", iZzu), null);
        }
        String str = zzfj.zza;
        int i12 = ((iMax + iZzu) - 1) / iZzu;
        this.zzg = new byte[i11 * i12];
        this.zzh = new zzer((iZzu + iZzu) * i10 * i12);
        int i13 = ((zzaqlVar.zzc * zzaqlVar.zzd) * 8) / iZzu;
        zzt zztVar = new zzt();
        zztVar.zzm(MimeTypes.AUDIO_RAW);
        zztVar.zzh(i13);
        zztVar.zzi(i13);
        zztVar.zzn((iMax + iMax) * i10);
        zztVar.zzE(zzaqlVar.zzb);
        zztVar.zzF(zzaqlVar.zzc);
        zztVar.zzG(2);
        this.zzj = zztVar.zzM();
    }

    private final void zzd(int i10) {
        long jZzt = this.zzl + zzfj.zzt(this.zzn, 1000000L, this.zze.zzc, RoundingMode.DOWN);
        int iZzf = zzf(i10);
        this.zzd.zze(jZzt, 1, iZzf, this.zzm - iZzf, null);
        this.zzn += (long) i10;
        this.zzm -= iZzf;
    }

    private final int zze(int i10) {
        int i11 = this.zze.zzb;
        return i10 / (i11 + i11);
    }

    private final int zzf(int i10) {
        return (i10 + i10) * this.zze.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaqh
    public final void zza(long j10) {
        this.zzk = 0;
        this.zzl = j10;
        this.zzm = 0;
        this.zzn = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzaqh
    public final void zzb(int i10, long j10) {
        zzaqo zzaqoVar = new zzaqo(this.zze, this.zzf, i10, j10);
        this.zzc.zzw(zzaqoVar);
        zzagh zzaghVar = this.zzd;
        zzaghVar.zzz(this.zzj);
        zzaghVar.zzN(zzaqoVar.zza());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003c -> B:4:0x0021). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.zzaqh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzc(com.google.android.gms.internal.ads.zzaev r25, long r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqg.zzc(com.google.android.gms.internal.ads.zzaev, long):boolean");
    }
}
