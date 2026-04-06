package com.google.android.gms.internal.ads;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzcq implements zzcr {
    final /* synthetic */ zzct zza;
    private final float[] zzb;
    private float[] zzc;
    private float[] zzd;
    private float[] zze;
    private double zzf;
    private double zzg;
    private double zzh;

    public zzcq(zzct zzctVar) {
        Objects.requireNonNull(zzctVar);
        this.zza = zzctVar;
        this.zzb = new float[zzctVar.zzh()];
        this.zzc = new float[zzctVar.zzh() * zzctVar.zzg()];
        this.zzd = new float[zzctVar.zzh() * zzctVar.zzg()];
        this.zze = new float[zzctVar.zzh() * zzctVar.zzg()];
    }

    private final int zzs(float[] fArr, int i10, int i11, int i12) {
        int i13 = 255;
        int i14 = 0;
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d10 = 1.0d;
        int i15 = i11;
        while (true) {
            double d11 = i13;
            double d12 = i14;
            if (i15 > i12) {
                this.zzf = d10 / d12;
                this.zzg = d / d11;
                return i14;
            }
            int i16 = 0;
            double dAbs = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            while (i16 < i15) {
                int iZzg = this.zza.zzg() * i10;
                dAbs += (double) Math.abs(fArr[iZzg + i16] - fArr[(iZzg + i15) + i16]);
                i16++;
                i13 = i13;
            }
            int i17 = i13;
            double d13 = d12 * dAbs;
            double d14 = i15;
            double d15 = d10 * d14;
            if (d13 < d15) {
                d10 = dAbs;
            }
            if (d13 < d15) {
                i14 = i15;
            }
            double d16 = d11 * dAbs;
            double d17 = d14 * d;
            if (d16 > d17) {
                d = dAbs;
            }
            i13 = d16 > d17 ? i15 : i17;
            i15++;
        }
    }

    private final float[] zzt(float[] fArr, int i10, int i11) {
        zzct zzctVar = this.zza;
        int length = fArr.length / zzctVar.zzg();
        return i10 + i11 <= length ? fArr : Arrays.copyOf(fArr, androidx.compose.ui.graphics.vector.a.b(length, 3, 2, i11) * zzctVar.zzg());
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final int zza() {
        return 4;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzb(int i10, long j10, long j11) {
        int i11 = 0;
        while (true) {
            zzct zzctVar = this.zza;
            if (i11 >= zzctVar.zzg()) {
                return;
            }
            float[] fArr = this.zzd;
            int iZzg = zzctVar.zzg();
            int iZzj = zzctVar.zzj();
            float[] fArr2 = this.zze;
            int iZzg2 = (zzctVar.zzg() * i10) + i11;
            float f = fArr2[iZzg2];
            float f8 = fArr2[iZzg2 + zzctVar.zzg()];
            long jZzm = ((long) zzctVar.zzm()) * j10;
            long jZzl = ((long) zzctVar.zzl()) * j11;
            long jZzl2 = ((long) (zzctVar.zzl() + 1)) * j11;
            long j12 = jZzl2 - jZzm;
            fArr[(iZzj * iZzg) + i11] = ((j12 * f) + ((r12 - j12) * f8)) / (jZzl2 - jZzl);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final boolean zzc() {
        double d = this.zzf;
        return d != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && this.zza.zzn() != 0 && this.zzg <= d * 3.0d && d + d > this.zzh * 3.0d;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzd(int i10, int i11) {
        int iZzg;
        int i12 = 0;
        while (true) {
            zzct zzctVar = this.zza;
            if (i12 >= zzctVar.zzh() / i11) {
                return;
            }
            double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            int i13 = 0;
            while (true) {
                iZzg = zzctVar.zzg() * i11;
                if (i13 < iZzg) {
                    d += (double) this.zzc[(iZzg * i12) + (zzctVar.zzg() * i10) + i13];
                    i13++;
                }
            }
            this.zzb[i12] = (float) (d / ((double) iZzg));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final int zze(int i10, int i11, int i12) {
        return zzs(this.zzb, 0, i11, i12);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final int zzf(int i10, int i11, int i12) {
        return zzs(this.zzc, i10, i11, i12);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzg() {
        this.zzh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.zzf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.zzg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzh(int i10, int i11, int i12, int i13, int i14) {
        float[] fArr = this.zzd;
        float[] fArr2 = this.zzc;
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i13 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i12 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                fArr[i18] = ((fArr2[i17] * i19) + (fArr2[i16] * (i10 - i19))) / i10;
                i18 += i11;
                i16 += i11;
                i17 += i11;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzi() {
        this.zzh = this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzj(int i10) {
        this.zzc = zzt(this.zzc, this.zza.zzi(), i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzk(int i10) {
        this.zzd = zzt(this.zzd, this.zza.zzj(), i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzl(int i10) {
        this.zze = zzt(this.zze, this.zza.zzk(), i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzm(int i10, int i11) {
        for (int i12 = 0; i12 < this.zza.zzg() * i11; i12++) {
            this.zzc[i10 + i12] = 0.0f;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzn(ByteBuffer byteBuffer, int i10) {
        zzct zzctVar = this.zza;
        byteBuffer.asFloatBuffer().get(this.zzc, zzctVar.zzi() * zzctVar.zzg(), i10 / 4);
        byteBuffer.position(byteBuffer.position() + i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final void zzo(ByteBuffer byteBuffer, int i10) {
        zzct zzctVar = this.zza;
        byteBuffer.asFloatBuffer().put(this.zzd, 0, zzctVar.zzg() * i10);
        byteBuffer.position((i10 * 4 * zzctVar.zzg()) + byteBuffer.position());
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final /* synthetic */ Object zzp() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final /* synthetic */ Object zzq() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final /* synthetic */ Object zzr() {
        return this.zzc;
    }
}
