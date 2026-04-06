package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import androidx.media3.ui.k;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzayc implements PackageManager$OnChecksumsReadyListener {
    final zzhah zza = zzhah.zze();

    public final void onChecksumsReady(List list) {
        int size;
        int i10;
        if (list == null) {
            this.zza.zza("");
            return;
        }
        try {
            size = list.size();
        } catch (Throwable unused) {
        }
        for (i10 = 0; i10 < size; i10++) {
            ApkChecksum apkChecksumC = k.c(list.get(i10));
            if (apkChecksumC.getType() == 8) {
                zzhah zzhahVar = this.zza;
                zzgxa zzgxaVarZzi = zzgxa.zzn().zzi();
                byte[] value = apkChecksumC.getValue();
                zzhahVar.zza(zzgxaVarZzi.zzj(value, 0, value.length));
                return;
            }
            this.zza.zza("");
        }
        this.zza.zza("");
    }
}
