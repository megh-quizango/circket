package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfr {
    public final String zza;

    private zzfr(int i10, int i11, String str) {
        this.zza = str;
    }

    @Nullable
    public static zzfr zza(zzer zzerVar) {
        String str;
        zzerVar.zzk(2);
        int iZzs = zzerVar.zzs();
        int i10 = iZzs >> 1;
        int i11 = iZzs & 1;
        int iZzs2 = zzerVar.zzs() >> 3;
        if (i10 == 4 || i10 == 5 || i10 == 7 || i10 == 8) {
            str = "dvhe";
        } else if (i10 == 9) {
            str = "dvav";
        } else {
            if (i10 != 10) {
                return null;
            }
            str = "dav1";
        }
        int i12 = iZzs2 | (i11 << 5);
        String str2 = i10 < 10 ? ".0" : ".";
        int length = str2.length() + 4;
        int length2 = String.valueOf(i10).length();
        int length3 = String.valueOf(i12).length();
        String str3 = i12 < 10 ? ".0" : ".";
        StringBuilder sb = new StringBuilder(androidx.compose.ui.graphics.vector.a.c(length + length2, length3, str3));
        sb.append(str);
        sb.append(str2);
        sb.append(i10);
        sb.append(str3);
        sb.append(i12);
        return new zzfr(i10, i12, sb.toString());
    }
}
