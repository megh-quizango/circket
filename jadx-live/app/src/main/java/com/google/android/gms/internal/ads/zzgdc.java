package com.google.android.gms.internal.ads;

import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgdc {
    private final ExecutorService zza;

    public zzgdc(ExecutorService executorService) {
        this.zza = executorService;
    }

    public final zzgct zza(File file, zzidc zzidcVar, Function function) {
        return new zzgdb(file, this.zza, new zzgcz(zzidcVar), function);
    }

    public final zzgct zzb(File file, byte[] bArr, Function function) {
        return new zzgdb(file, this.zza, new zzgcv(bArr), function);
    }
}
