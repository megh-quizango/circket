package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgyh;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzhad extends zzgyh.zzf implements Runnable {
    private final Runnable zza;

    public zzhad(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzb(th);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgyh
    public final String zzd() {
        String string = this.zza.toString();
        return androidx.compose.ui.graphics.vector.a.n(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }
}
