package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhat implements zzhbl {
    private final InputStream zza;

    private zzhat(InputStream inputStream) {
        this.zza = inputStream;
    }

    public static zzhbl zza(byte[] bArr) {
        return new zzhat(new ByteArrayInputStream(bArr));
    }

    @Override // com.google.android.gms.internal.ads.zzhbl
    public final zzhql zzb() throws IOException {
        try {
            return zzhql.zzg(this.zza, zzibb.zza());
        } finally {
            this.zza.close();
        }
    }
}
