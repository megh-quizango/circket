package ba;

import ba.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f907a;
    public static final long[] b;

    static {
        int[] iArr = new int[256];
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            iArr[i11] = "0123456789abcdef".charAt(i11 & 15) | ("0123456789abcdef".charAt(i11 >> 4) << '\b');
        }
        f907a = iArr;
        int[] iArr2 = new int[256];
        for (int i12 = 0; i12 < 256; i12++) {
            iArr2[i12] = "0123456789ABCDEF".charAt(i12 & 15) | ("0123456789ABCDEF".charAt(i12 >> 4) << '\b');
        }
        int[] iArr3 = new int[256];
        for (int i13 = 0; i13 < 256; i13++) {
            iArr3[i13] = -1;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i14)] = i15;
            i14++;
            i15++;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i16)] = i17;
            i16++;
            i17++;
        }
        long[] jArr = new long[256];
        for (int i18 = 0; i18 < 256; i18++) {
            jArr[i18] = -1;
        }
        int i19 = 0;
        int i20 = 0;
        while (i19 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i19)] = i20;
            i19++;
            i20++;
        }
        int i21 = 0;
        while (i10 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i10)] = i21;
            i10++;
            i21++;
        }
        b = jArr;
    }

    public static final void a(int i10, int i11, String str) {
        int i12 = i11 - i10;
        if (i12 < 1) {
            String strSubstring = str.substring(i10, i11);
            kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
            throw new NumberFormatException("Expected at least 1 hexadecimal digits at index " + i10 + ", but was \"" + strSubstring + "\" of length " + i12);
        }
        if (i12 > 16) {
            int i13 = (i12 + i10) - 16;
            while (i10 < i13) {
                if (str.charAt(i10) != '0') {
                    StringBuilder sbP = a5.a.p(i10, "Expected the hexadecimal digit '0' at index ", ", but was '");
                    sbP.append(str.charAt(i10));
                    sbP.append("'.\nThe result won't fit the type being parsed.");
                    throw new NumberFormatException(sbP.toString());
                }
                i10++;
            }
        }
    }

    public static long b(int i10, int i11, String str) {
        int length;
        h.d.getClass();
        h format = h.e;
        kotlin.jvm.internal.s.g(format, "format");
        e9.c cVar = e9.g.Companion;
        int length2 = str.length();
        cVar.getClass();
        e9.c.a(i10, i11, length2);
        h.c cVar2 = format.c;
        if (cVar2.e) {
            a(i10, i11, str);
            return c(i10, i11, str);
        }
        String str2 = cVar2.f910a;
        String str3 = cVar2.b;
        boolean z10 = cVar2.f;
        if ((i11 - i10) - str2.length() <= str3.length()) {
            String strSubstring = str.substring(i10, i11);
            kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
            StringBuilder sbP = androidx.compose.ui.graphics.vector.a.p("Expected a hexadecimal number with prefix \"", str2, "\" and suffix \"", str3, "\", but was ");
            sbP.append(strSubstring);
            throw new NumberFormatException(sbP.toString());
        }
        if (str2.length() == 0) {
            length = i10;
        } else {
            int length3 = str2.length();
            for (int i12 = 0; i12 < length3; i12++) {
                if (!b.d(str2.charAt(i12), str.charAt(i10 + i12), z10)) {
                    d(i10, i11, str, str2, "prefix");
                    throw null;
                }
            }
            length = str2.length() + i10;
        }
        int length4 = i11 - str3.length();
        if (str3.length() != 0) {
            int length5 = str3.length();
            for (int i13 = 0; i13 < length5; i13++) {
                if (!b.d(str3.charAt(i13), str.charAt(length4 + i13), z10)) {
                    d(length4, i11, str, str3, "suffix");
                    throw null;
                }
            }
        }
        a(length, length4, str);
        return c(str2.length() + i10, i11 - str3.length(), str);
    }

    public static final long c(int i10, int i11, String str) {
        long j10 = 0;
        while (i10 < i11) {
            long j11 = j10 << 4;
            char cCharAt = str.charAt(i10);
            if ((cCharAt >>> '\b') == 0) {
                long j12 = b[cCharAt];
                if (j12 >= 0) {
                    j10 = j11 | j12;
                    i10++;
                }
            }
            StringBuilder sbP = a5.a.p(i10, "Expected a hexadecimal digit at index ", ", but was ");
            sbP.append(str.charAt(i10));
            throw new NumberFormatException(sbP.toString());
        }
        return j10;
    }

    public static final void d(int i10, int i11, String str, String str2, String str3) {
        int length = str2.length() + i10;
        if (length <= i11) {
            i11 = length;
        }
        String strSubstring = str.substring(i10, i11);
        kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
        StringBuilder sbP = androidx.compose.ui.graphics.vector.a.p("Expected ", str3, " \"", str2, "\" at index ");
        sbP.append(i10);
        sbP.append(", but was ");
        sbP.append(strSubstring);
        throw new NumberFormatException(sbP.toString());
    }
}
