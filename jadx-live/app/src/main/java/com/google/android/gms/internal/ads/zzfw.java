package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class zzfw {
    public final int zzd;

    public static String zze(int i10) {
        char c = (char) ((i10 >> 24) & 255);
        char c10 = (char) ((i10 >> 16) & 255);
        char c11 = (char) ((i10 >> 8) & 255);
        char c12 = (char) (i10 & 255);
        StringBuilder sb = new StringBuilder(a5.a.c(String.valueOf(c).length(), String.valueOf(c10).length(), String.valueOf(c11).length(), String.valueOf(c12).length()));
        sb.append(c);
        sb.append(c10);
        sb.append(c11);
        sb.append(c12);
        return sb.toString();
    }

    public String toString() {
        return zze(this.zzd);
    }
}
