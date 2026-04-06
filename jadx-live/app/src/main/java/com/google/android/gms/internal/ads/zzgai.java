package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgai {
    private static zzgai zzb;
    final zzgaj zza;

    private zzgai(Context context) {
        this.zza = zzgaj.zza(context);
    }

    public static final zzgai zza(Context context) {
        zzgai zzgaiVar;
        synchronized (zzgai.class) {
            try {
                if (zzb == null) {
                    zzb = new zzgai(context);
                }
                zzgaiVar = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgaiVar;
    }

    public final void zzb(boolean z10) throws IOException {
        synchronized (zzgai.class) {
            try {
                zzgaj zzgajVar = this.zza;
                zzgajVar.zzb("paidv2_publisher_option", Boolean.valueOf(z10));
                if (!z10) {
                    zzgajVar.zzf("paidv2_creation_time");
                    zzgajVar.zzf("paidv2_id");
                    zzgajVar.zzf("vendor_scoped_gpid_v2_id");
                    zzgajVar.zzf("vendor_scoped_gpid_v2_creation_time");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzc() {
        boolean zZze;
        synchronized (zzgai.class) {
            zZze = this.zza.zze("paidv2_publisher_option", true);
        }
        return zZze;
    }

    public final void zzd(boolean z10) throws IOException {
        synchronized (zzgai.class) {
            this.zza.zzb("paidv2_user_option", Boolean.valueOf(z10));
        }
    }

    public final boolean zze() {
        boolean zZze;
        synchronized (zzgai.class) {
            zZze = this.zza.zze("paidv2_user_option", true);
        }
        return zZze;
    }
}
