package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.media3.common.C;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzsn implements zzqa {
    final /* synthetic */ zzsw zza;
    private final zzql zzb;

    public /* synthetic */ zzsn(zzsw zzswVar, zzql zzqlVar, byte[] bArr) {
        Objects.requireNonNull(zzswVar);
        this.zza = zzswVar;
        this.zzb = zzqlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void zza(long j10) {
        zzsw zzswVar = this.zza;
        if (equals(zzswVar.zzI()) && zzswVar.zzJ() != null) {
            ((zzsz) zzswVar.zzJ()).zza.zzaw().zzd(j10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void zzb() {
        zzmk zzmkVarZzaY;
        zzsw zzswVar = this.zza;
        if (equals(zzswVar.zzI()) && zzswVar.zzJ() != null && zzswVar.zzN() && (zzmkVarZzaY = ((zzsz) zzswVar.zzJ()).zza.zzaY()) != null) {
            zzmkVarZzaY.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void zzc() {
        zzsw zzswVar = this.zza;
        if (equals(zzswVar.zzI())) {
            zzswVar.zzM(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void zzd() {
        long jZzr;
        zzsw zzswVar = this.zza;
        if (equals(zzswVar.zzI()) && zzswVar.zzJ() != null) {
            if (zzswVar.zzK().zzj() != -1) {
                long jZzj = zzswVar.zzK().zzk().zze / zzswVar.zzK().zzj();
                zzqc zzqcVarZzL = zzswVar.zzL();
                zzqcVarZzL.getClass();
                jZzr = zzfj.zzr(jZzj, zzqcVarZzL.zzi());
            } else {
                jZzr = C.TIME_UNSET;
            }
            ((zzsz) zzswVar.zzJ()).zza.zzaw().zze(zzswVar.zzK().zzk().zze, zzfj.zzp(jZzr), SystemClock.elapsedRealtime() - zzswVar.zzO());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqa
    public final void zze() {
        zzsw.zza.getAndDecrement();
        zzsw zzswVar = this.zza;
        if (zzswVar.zzJ() != null) {
            zzql zzqlVar = this.zzb;
            ((zzsz) zzswVar.zzJ()).zza.zzaw().zzl(new zzrd(zzqlVar.zza, zzqlVar.zzb, zzqlVar.zzc, false, false, zzqlVar.zze));
        }
    }
}
