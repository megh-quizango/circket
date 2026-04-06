package ba;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class y extends x {
    public static String h(char[] cArr, int i10, int i11) {
        e9.c cVar = e9.g.Companion;
        int length = cArr.length;
        cVar.getClass();
        e9.c.a(i10, i11, length);
        return new String(cArr, i10, i11 - i10);
    }

    public static boolean i(CharSequence charSequence, CharSequence charSequence2) {
        boolean z10 = charSequence instanceof String;
        if (z10 && charSequence2 != null) {
            return ((String) charSequence).contentEquals(charSequence2);
        }
        if (z10 && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence != null && charSequence2 != null && charSequence.length() == charSequence2.length()) {
            int length = charSequence.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (charSequence.charAt(i10) == charSequence2.charAt(i10)) {
                }
            }
            return true;
        }
        return false;
    }

    public static String j(byte[] bArr) {
        kotlin.jvm.internal.s.g(bArr, "<this>");
        return new String(bArr, c.f904a);
    }

    public static boolean k(String str, String suffix, boolean z10) {
        kotlin.jvm.internal.s.g(str, "<this>");
        kotlin.jvm.internal.s.g(suffix, "suffix");
        return !z10 ? str.endsWith(suffix) : n(str, str.length() - suffix.length(), true, suffix, 0, suffix.length());
    }

    public static boolean l(String str, String str2) {
        return str == null ? str2 == null : str.equalsIgnoreCase(str2);
    }

    public static void m() {
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.s.f(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
    }

    public static boolean n(String str, int i10, boolean z10, String other, int i11, int i12) {
        kotlin.jvm.internal.s.g(str, "<this>");
        kotlin.jvm.internal.s.g(other, "other");
        return !z10 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z10, i10, other, i11, i12);
    }

    public static String o(int i10, String str) {
        kotlin.jvm.internal.s.g(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(a5.a.i("Count 'n' must be non-negative, but was ", i10, '.').toString());
        }
        if (i10 == 0) {
            return "";
        }
        int i11 = 1;
        if (i10 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                cArr[i12] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i10);
        if (1 <= i10) {
            while (true) {
                sb.append((CharSequence) str);
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.s.d(string);
        return string;
    }

    public static String p(String str, char c, char c10) {
        kotlin.jvm.internal.s.g(str, "<this>");
        String strReplace = str.replace(c, c10);
        kotlin.jvm.internal.s.f(strReplace, "replace(...)");
        return strReplace;
    }

    public static String q(String str, String oldValue, String newValue) {
        kotlin.jvm.internal.s.g(str, "<this>");
        kotlin.jvm.internal.s.g(oldValue, "oldValue");
        kotlin.jvm.internal.s.g(newValue, "newValue");
        int iX = a0.x(str, oldValue, 0, false);
        if (iX < 0) {
            return str;
        }
        int length = oldValue.length();
        int i10 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i11 = 0;
        do {
            sb.append((CharSequence) str, i11, iX);
            sb.append(newValue);
            i11 = iX + length;
            if (iX >= str.length()) {
                break;
            }
            iX = a0.x(str, oldValue, iX + i10, false);
        } while (iX > 0);
        sb.append((CharSequence) str, i11, str.length());
        String string = sb.toString();
        kotlin.jvm.internal.s.f(string, "toString(...)");
        return string;
    }

    public static boolean r(String str, String str2, int i10, boolean z10) {
        kotlin.jvm.internal.s.g(str, "<this>");
        return !z10 ? str.startsWith(str2, i10) : n(str, i10, z10, str2, 0, str2.length());
    }

    public static boolean s(String str, String prefix, boolean z10) {
        kotlin.jvm.internal.s.g(str, "<this>");
        kotlin.jvm.internal.s.g(prefix, "prefix");
        return !z10 ? str.startsWith(prefix) : n(str, 0, z10, prefix, 0, prefix.length());
    }
}
