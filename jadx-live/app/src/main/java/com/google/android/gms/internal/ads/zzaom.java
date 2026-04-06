package com.google.android.gms.internal.ads;

import androidx.media3.common.C;
import androidx.media3.common.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaom implements zzaon {
    private final List zza;
    private final zzagh[] zzc;
    private boolean zzd;
    private int zze;
    private int zzf;
    private final String zzb = MimeTypes.VIDEO_MP2T;
    private long zzg = C.TIME_UNSET;

    public zzaom(List list, String str) {
        this.zza = list;
        this.zzc = new zzagh[list.size()];
    }

    private final boolean zzf(zzer zzerVar, int i10) {
        if (zzerVar.zzd() == 0) {
            return false;
        }
        if (zzerVar.zzs() != i10) {
            this.zzd = false;
        }
        this.zze--;
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zza() {
        this.zzd = false;
        this.zzg = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzb(zzaex zzaexVar, zzaqb zzaqbVar) {
        int i10 = 0;
        while (true) {
            zzagh[] zzaghVarArr = this.zzc;
            if (i10 >= zzaghVarArr.length) {
                return;
            }
            zzapy zzapyVar = (zzapy) this.zza.get(i10);
            zzaqbVar.zza();
            zzagh zzaghVarZzu = zzaexVar.zzu(zzaqbVar.zzb(), 3);
            zzt zztVar = new zzt();
            zztVar.zza(zzaqbVar.zzc());
            zztVar.zzl(this.zzb);
            zztVar.zzm(MimeTypes.APPLICATION_DVBSUBS);
            zztVar.zzp(Collections.singletonList(zzapyVar.zzb));
            zztVar.zze(zzapyVar.zza);
            zzaghVarZzu.zzz(zztVar.zzM());
            zzaghVarArr[i10] = zzaghVarZzu;
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzc(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.zzd = true;
        this.zzg = j10;
        this.zzf = 0;
        this.zze = 2;
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzd(zzer zzerVar) {
        if (this.zzd) {
            if (this.zze != 2 || zzf(zzerVar, 32)) {
                if (this.zze != 1 || zzf(zzerVar, 0)) {
                    int iZzg = zzerVar.zzg();
                    int iZzd = zzerVar.zzd();
                    for (zzagh zzaghVar : this.zzc) {
                        zzerVar.zzh(iZzg);
                        zzaghVar.zzc(zzerVar, iZzd);
                    }
                    this.zzf += iZzd;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zze(boolean z10) {
        if (this.zzd) {
            zzgrc.zzi(this.zzg != C.TIME_UNSET);
            for (zzagh zzaghVar : this.zzc) {
                zzaghVar.zze(this.zzg, 1, this.zzf, 0, null);
            }
            this.zzd = false;
        }
    }
}
