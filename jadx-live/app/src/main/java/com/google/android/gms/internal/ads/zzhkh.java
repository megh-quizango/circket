package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhkh {
    public static final zzhye zza = zzhye.zza(new byte[0]);

    public static final zzhye zza(int i10) {
        return zzhye.zza(ByteBuffer.allocate(5).put((byte) 0).putInt(i10).array());
    }

    public static final zzhye zzb(int i10) {
        return zzhye.zza(ByteBuffer.allocate(5).put((byte) 1).putInt(i10).array());
    }
}
