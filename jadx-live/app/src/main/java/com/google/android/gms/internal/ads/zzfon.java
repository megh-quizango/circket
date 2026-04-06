package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.regex.Pattern;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfon {
    public static boolean zza(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzke), str);
    }

    public static void zzb(f0 f0Var, zzfoe zzfoeVar) {
        if (((Boolean) zzbix.zzc.zze()).booleanValue()) {
            zzgzo.zzr(zzgzg.zzw(f0Var), new zzfoj(zzfoeVar), zzcei.zzg);
        }
    }

    public static zzfmu zzc(final zzfoe zzfoeVar) {
        return new zzfmu() { // from class: com.google.android.gms.internal.ads.zzfom
            @Override // com.google.android.gms.internal.ads.zzfmu
            public final /* synthetic */ Object zza(Object obj) {
                if (((Boolean) zzbix.zzc.zze()).booleanValue()) {
                    zzfoeVar.zza();
                }
                return obj;
            }
        };
    }

    public static void zzd(f0 f0Var, zzfoo zzfooVar, zzfoe zzfoeVar) {
        zzh(f0Var, zzfooVar, zzfoeVar, false);
    }

    public static void zze(f0 f0Var, zzfoo zzfooVar, zzfoe zzfoeVar) {
        zzh(f0Var, zzfooVar, zzfoeVar, true);
    }

    public static void zzf(f0 f0Var, zzfoo zzfooVar, zzfoe zzfoeVar) {
        if (((Boolean) zzbix.zzc.zze()).booleanValue()) {
            zzgzo.zzr(zzgzg.zzw(f0Var), new zzfol(zzfooVar, zzfoeVar), zzcei.zzg);
        }
    }

    public static int zzg(zzfjk zzfjkVar) {
        int iZzg = com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzg(zzfjkVar) - 1;
        return (iZzg == 0 || iZzg == 1) ? 7 : 23;
    }

    private static void zzh(f0 f0Var, zzfoo zzfooVar, zzfoe zzfoeVar, boolean z10) {
        if (((Boolean) zzbix.zzc.zze()).booleanValue()) {
            zzgzo.zzr(zzgzg.zzw(f0Var), new zzfok(zzfooVar, zzfoeVar, z10), zzcei.zzg);
        }
    }
}
