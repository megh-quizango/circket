package com.google.android.gms.internal.ads;

import androidx.collection.SieveCacheKt;
import androidx.media3.common.C;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzada {
    private final zzacs zza;
    private final zzact zzf;
    private long zzk;
    private final zzabs zzl;
    private final zzacq zzb = new zzacq();
    private final zzff zzc = new zzff(10);
    private final zzff zzd = new zzff(10);
    private final zzeg zze = new zzeg(16);
    private long zzg = C.TIME_UNSET;
    private zzbv zzj = zzbv.zza;
    private long zzh = C.TIME_UNSET;
    private long zzi = C.TIME_UNSET;

    public zzada(zzabs zzabsVar, zzacs zzacsVar, zzact zzactVar) {
        this.zzl = zzabsVar;
        this.zza = zzacsVar;
        this.zzf = zzactVar;
    }

    private static Object zzh(zzff zzffVar) {
        zzgrc.zza(zzffVar.zzc() > 0);
        while (zzffVar.zzc() > 1) {
            zzffVar.zzd();
        }
        Object objZzd = zzffVar.zzd();
        objZzd.getClass();
        return objZzd;
    }

    public final void zza() {
        this.zze.zze();
        this.zzg = C.TIME_UNSET;
        this.zzh = C.TIME_UNSET;
        this.zzi = C.TIME_UNSET;
        zzff zzffVar = this.zzd;
        if (zzffVar.zzc() > 0) {
            this.zzk = ((Long) zzh(zzffVar)).longValue();
        }
        zzff zzffVar2 = this.zzc;
        if (zzffVar2.zzc() > 0) {
            zzffVar2.zza(0L, (zzbv) zzh(zzffVar2));
        }
    }

    public final void zzb(long j10, long j11) throws zziw {
        while (true) {
            zzeg zzegVar = this.zze;
            if (zzegVar.zzd()) {
                return;
            }
            zzff zzffVar = this.zzd;
            long jZzc = zzegVar.zzc();
            Long l = (Long) zzffVar.zze(jZzc);
            if (l != null && l.longValue() != this.zzk) {
                this.zzk = l.longValue();
                this.zza.zza(2);
            }
            zzacs zzacsVar = this.zza;
            long j12 = this.zzk;
            zzacq zzacqVar = this.zzb;
            int iZzk = zzacsVar.zzk(jZzc, j10, j11, j12, false, false, zzacqVar);
            if (iZzk != 5 && iZzk != 4) {
                this.zzf.zza(jZzc, zzacqVar.zza());
            }
            if (iZzk == 0 || iZzk == 1) {
                this.zzh = jZzc;
                long jZzb = zzegVar.zzb();
                zzbv zzbvVar = (zzbv) this.zzc.zze(jZzb);
                if (zzbvVar != null && !zzbvVar.equals(zzbv.zza) && !zzbvVar.equals(this.zzj)) {
                    this.zzj = zzbvVar;
                    this.zzl.zza(zzbvVar);
                }
                this.zzl.zzb(iZzk == 0 ? System.nanoTime() : zzacqVar.zzb(), jZzb, zzacsVar.zzf());
            } else if (iZzk == 2 || iZzk == 3) {
                this.zzh = jZzc;
                zzegVar.zzb();
                final zzabs zzabsVar = this.zzl;
                Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzabq
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzabsVar.zza.zzB().zzc();
                    }
                };
                zzabt zzabtVar = zzabsVar.zza;
                zzabtVar.zzC().execute(runnable);
                ((zzadp) zzabtVar.zzz().remove()).zzb();
            } else if (iZzk != 4) {
                return;
            } else {
                this.zzh = jZzc;
            }
        }
    }

    public final void zzc(int i10, int i11) {
        long j10 = this.zzg;
        this.zzc.zza(j10 == C.TIME_UNSET ? 0L : j10 + 1, new zzbv(i10, i11, 1.0f));
    }

    public final void zzd(int i10, long j10) {
        if (this.zze.zzd()) {
            this.zza.zza(i10);
            this.zzk = j10;
        } else {
            zzff zzffVar = this.zzd;
            long j11 = this.zzg;
            zzffVar.zza(j11 == C.TIME_UNSET ? SieveCacheKt.NodeMetaMask : j11 + 1, Long.valueOf(j10));
        }
    }

    public final void zze(long j10) {
        this.zze.zza(j10);
        this.zzg = j10;
        this.zzi = C.TIME_UNSET;
    }

    public final void zzf() {
        long j10 = this.zzg;
        if (j10 == C.TIME_UNSET) {
            j10 = Long.MIN_VALUE;
            this.zzg = Long.MIN_VALUE;
            this.zzh = Long.MIN_VALUE;
        }
        this.zzi = j10;
    }

    public final boolean zzg() {
        long j10 = this.zzi;
        return j10 != C.TIME_UNSET && this.zzh == j10;
    }
}
