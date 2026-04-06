package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhau {
    private final OutputStream zza;

    private zzhau(OutputStream outputStream) {
        this.zza = outputStream;
    }

    public static zzhau zzb(OutputStream outputStream) {
        return new zzhau(outputStream);
    }

    public final void zza(zzhql zzhqlVar) throws IOException {
        try {
            zzhqlVar.zzaO(this.zza);
        } finally {
            this.zza.close();
        }
    }
}
