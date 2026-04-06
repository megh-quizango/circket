package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhs extends zzhq {
    public final int zzc;

    public zzhs(int i10, @Nullable String str, @Nullable IOException iOException, Map map, zzhf zzhfVar, byte[] bArr) {
        super(androidx.compose.ui.graphics.vector.a.m(new StringBuilder(String.valueOf(i10).length() + 15), "Response code: ", i10), iOException, zzhfVar, 2004, 1);
        this.zzc = i10;
    }
}
