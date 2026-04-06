package com.google.android.gms.internal.ads;

import java.io.File;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzasq implements zzast {
    final /* synthetic */ File zza;

    public zzasq(zzasu zzasuVar, File file) {
        this.zza = file;
        Objects.requireNonNull(zzasuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzast
    public final File zza() {
        return this.zza;
    }
}
