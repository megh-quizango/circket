package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class zzhc extends IOException {
    public final int zza;

    public zzhc(int i10) {
        this.zza = i10;
    }

    public zzhc(@Nullable String str, int i10) {
        super(str);
        this.zza = i10;
    }

    public zzhc(@Nullable String str, @Nullable Throwable th, int i10) {
        super(str, th);
        this.zza = i10;
    }

    public zzhc(@Nullable Throwable th, int i10) {
        super(th);
        this.zza = i10;
    }
}
