package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzghi {
    private final Context zza;
    private final zzgoe zzb;
    private final zzgfe zzc;
    private final String zzd;

    public zzghi(Context context, zzgoe zzgoeVar, zzgfe zzgfeVar, zzgbf zzgbfVar) {
        this.zza = context;
        this.zzb = zzgoeVar;
        this.zzc = zzgfeVar;
        this.zzd = zzgbfVar.zzb();
    }

    public final String zza(boolean z10, long j10) {
        String string;
        zzgoc zzgocVarZza = this.zzb.zza(55);
        try {
            try {
                try {
                    zzgocVarZza.zza();
                    zzaxp zzaxpVarZza = zzaxq.zza();
                    zzaxpVarZza.zzb(this.zzd);
                    zzaxpVarZza.zza("0.825731049");
                    zzaxpVarZza.zzd(this.zza.getPackageName());
                    zzaxpVarZza.zzc(System.currentTimeMillis() / 1000);
                    zzaxpVarZza.zzf((System.currentTimeMillis() - j10) / 1000);
                    try {
                        zzaxpVarZza.zze(r0.getPackageManager().getPackageInfo(r0.getPackageName(), 0).versionCode);
                    } catch (PackageManager.NameNotFoundException unused) {
                        zzaxpVarZza.zze(-1L);
                    }
                    zzgfe zzgfeVar = this.zzc;
                    if (!zzgfeVar.zzc()) {
                        zzgfeVar.zza();
                    }
                    zzaxw zzaxwVarZzf = zzgfeVar.zzf(((zzaxq) zzaxpVarZza.zzbu()).zzaN(), null);
                    zzaxwVarZzf.zzc(5);
                    zzaxwVarZzf.zzd(2);
                    string = zzgca.zza(((zzaxx) zzaxwVarZzf.zzbu()).zzaN(), true);
                } catch (UnsupportedEncodingException e) {
                    zzgocVarZza.zzb(e);
                    string = Integer.toString(7);
                }
                zzgocVarZza.zzc();
                return string;
            } catch (Throwable th) {
                zzgocVarZza.zzb(th);
                throw th;
            }
        } catch (Throwable th2) {
            zzgocVarZza.zzc();
            throw th2;
        }
    }
}
