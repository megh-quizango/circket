package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzgrv implements Serializable, zzgru {
    final zzgru zza;
    volatile transient boolean zzb;
    transient Object zzc;
    private final transient zzgsb zzd = new zzgsb();

    public zzgrv(zzgru zzgruVar) {
        this.zza = zzgruVar;
    }

    public final String toString() {
        Object objN;
        if (this.zzb) {
            String strValueOf = String.valueOf(this.zzc);
            objN = androidx.compose.ui.graphics.vector.a.n(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        } else {
            objN = this.zza;
        }
        String string = objN.toString();
        return androidx.compose.ui.graphics.vector.a.n(new StringBuilder(string.length() + 19), "Suppliers.memoize(", string, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgru
    public final Object zza() {
        if (!this.zzb) {
            synchronized (this.zzd) {
                try {
                    if (!this.zzb) {
                        Object objZza = this.zza.zza();
                        this.zzc = objZza;
                        this.zzb = true;
                        return objZza;
                    }
                } finally {
                }
            }
        }
        return this.zzc;
    }
}
