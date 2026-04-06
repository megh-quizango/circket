package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzey {
    final /* synthetic */ zzfa zza;
    private final int zzb;

    @Nullable
    private Object zzc;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;

    public zzey(zzfa zzfaVar, int i10) {
        Objects.requireNonNull(zzfaVar);
        this.zza = zzfaVar;
        this.zzb = i10;
    }

    public final void zza() {
        long jZzt;
        zzfa zzfaVar = this.zza;
        zzbf zzbfVarZzq = zzfaVar.zzd().zzq();
        Object objZzf = zzbfVarZzq.zzg() ? null : zzbfVarZzq.zzf(zzfaVar.zzd().zzr());
        zzbb zzbbVarZzd = zzfaVar.zzd();
        zzbb zzbbVarZzd2 = zzfaVar.zzd();
        zzbb zzbbVarZzd3 = zzfaVar.zzd();
        int iZzy = zzbbVarZzd.zzy();
        int iZzz = zzbbVarZzd2.zzz();
        long jZzu = zzbbVarZzd3.zzu();
        if (objZzf == null || iZzy != -1) {
            jZzt = iZzy != -1 ? zzfaVar.zzd().zzt() : -9223372036854775807L;
        } else {
            zzbfVarZzq.zzo(objZzf, zzfaVar.zzf());
            jZzu -= zzfj.zzp(0L);
            jZzt = zzfj.zzp(zzfaVar.zzf().zzd);
            iZzy = -1;
        }
        boolean zZza = zzfaVar.zzd().zza();
        if (!zZza || jZzt == C.TIME_UNSET || jZzu < jZzt) {
            zzfaVar.zzg().zzk(3);
            if (zZza && jZzt != C.TIME_UNSET) {
                zzfaVar.zzg().zzi(3, (int) Math.ceil((jZzt - jZzu) / zzfaVar.zzd().zzn().zzb));
            }
            this.zzf = false;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzf && Objects.equals(objZzf, this.zzc) && iZzy == this.zzd && iZzz == this.zze) {
            long j10 = jElapsedRealtime - this.zzg;
            int i10 = this.zzb;
            if (j10 >= i10) {
                zzfaVar.zze().zza(new zzfb(3, i10));
                return;
            }
            return;
        }
        this.zzf = true;
        this.zzg = jElapsedRealtime;
        this.zzc = objZzf;
        this.zzd = iZzy;
        this.zze = iZzz;
        zzfaVar.zzg().zzk(3);
        zzfaVar.zzg().zzi(3, this.zzb);
    }
}
