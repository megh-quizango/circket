package ba;

import e9.e0;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a0 extends y {
    public static /* synthetic */ int A(CharSequence charSequence, String str, int i10, boolean z10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return x(charSequence, str, i10, z10);
    }

    public static final int B(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i10);
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iW = w(charSequence);
        if (i10 > iW) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i10);
            for (char c : cArr) {
                if (b.d(c, cCharAt, z10)) {
                    return i10;
                }
            }
            if (i10 == iW) {
                return -1;
            }
            i10++;
        }
    }

    public static boolean C(CharSequence charSequence) {
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!a.b(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static int D(int i10, String str, String string) {
        int iW = (i10 & 2) != 0 ? w(str) : 0;
        kotlin.jvm.internal.s.g(str, "<this>");
        kotlin.jvm.internal.s.g(string, "string");
        return str.lastIndexOf(string, iW);
    }

    public static int E(String str, char c, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = w(str);
        }
        kotlin.jvm.internal.s.g(str, "<this>");
        return str.lastIndexOf(c, i10);
    }

    public static String F(int i10, String str) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.s.g(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i10, "Desired length ", " is less than zero."));
        }
        if (i10 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i10);
            int length = i10 - str.length();
            int i11 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static final boolean G(CharSequence charSequence, int i10, CharSequence other, int i11, int i12, boolean z10) {
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        kotlin.jvm.internal.s.g(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!b.d(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String H(String str, String prefix) {
        kotlin.jvm.internal.s.g(str, "<this>");
        kotlin.jvm.internal.s.g(prefix, "prefix");
        if (!P(str, prefix)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String I(String str, String str2) {
        if (!v(str2, str)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - str2.length());
        kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static StringBuilder J(String str, int i10, int i11, CharSequence replacement) {
        kotlin.jvm.internal.s.g(str, "<this>");
        kotlin.jvm.internal.s.g(replacement, "replacement");
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(androidx.compose.foundation.b.o(i11, i10, "End index (", ") is less than start index (", ")."));
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str, 0, i10);
        sb.append(replacement);
        sb.append((CharSequence) str, i11, str.length());
        return sb;
    }

    public static final void K(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(a5.a.h(i10, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List L(String str, CharSequence charSequence, int i10) {
        K(i10);
        int iX = x(charSequence, str, 0, false);
        if (iX == -1 || i10 == 1) {
            return e9.c0.c(charSequence.toString());
        }
        boolean z10 = i10 > 0;
        int i11 = 10;
        if (z10 && i10 <= 10) {
            i11 = i10;
        }
        ArrayList arrayList = new ArrayList(i11);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iX).toString());
            length = str.length() + iX;
            if (z10 && arrayList.size() == i10 - 1) {
                break;
            }
            iX = x(charSequence, str, length, false);
        } while (iX != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List M(CharSequence charSequence, String[] strArr, int i10) {
        int i11 = (i10 & 4) != 0 ? 0 : 2;
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return L(str, charSequence, i11);
            }
        }
        K(i11);
        aa.s sVar = new aa.s(new e(charSequence, 0, i11, new androidx.compose.runtime.snapshots.e(e9.t.d(strArr), 3)));
        ArrayList arrayList = new ArrayList(e0.n(sVar, 10));
        for (y9.f range : sVar.f160j) {
            kotlin.jvm.internal.s.g(range, "range");
            arrayList.add(charSequence.subSequence(range.f4030j, range.k + 1).toString());
        }
        return arrayList;
    }

    public static List N(String str, char[] cArr) {
        kotlin.jvm.internal.s.g(str, "<this>");
        if (cArr.length == 1) {
            return L(String.valueOf(cArr[0]), str, 0);
        }
        K(0);
        aa.s sVar = new aa.s(new e(str, 0, 0, new androidx.compose.runtime.snapshots.e(cArr, 2)));
        ArrayList arrayList = new ArrayList(e0.n(sVar, 10));
        for (y9.f range : sVar.f160j) {
            kotlin.jvm.internal.s.g(range, "range");
            arrayList.add(str.subSequence(range.f4030j, range.k + 1).toString());
        }
        return arrayList;
    }

    public static boolean O(String str, char c) {
        return str.length() > 0 && b.d(str.charAt(0), c, false);
    }

    public static boolean P(String str, CharSequence prefix) {
        kotlin.jvm.internal.s.g(str, "<this>");
        kotlin.jvm.internal.s.g(prefix, "prefix");
        return prefix instanceof String ? y.s(str, (String) prefix, false) : G(str, 0, prefix, 0, prefix.length(), false);
    }

    public static String Q(char c, String str, String str2) {
        int iZ = z(str, c, 0, 6);
        if (iZ == -1) {
            return str2;
        }
        String strSubstring = str.substring(iZ + 1, str.length());
        kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String R(String str, String delimiter) {
        kotlin.jvm.internal.s.g(delimiter, "delimiter");
        int iA = A(str, delimiter, 0, false, 6);
        if (iA == -1) {
            return str;
        }
        String strSubstring = str.substring(delimiter.length() + iA, str.length());
        kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence S(String str) {
        kotlin.jvm.internal.s.g(str, "<this>");
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zB = a.b(str.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zB) {
                    break;
                }
                length--;
            } else if (zB) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return str.subSequence(i10, length + 1);
    }

    public static boolean t(CharSequence charSequence, CharSequence other, boolean z10) {
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        kotlin.jvm.internal.s.g(other, "other");
        if (other instanceof String) {
            if (A(charSequence, (String) other, 0, z10, 2) >= 0) {
                return true;
            }
        } else if (y(charSequence, other, 0, charSequence.length(), z10, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean u(CharSequence charSequence, char c) {
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        return z(charSequence, c, 0, 2) >= 0;
    }

    public static boolean v(String str, CharSequence charSequence) {
        return charSequence instanceof String ? y.k((String) charSequence, str, false) : G(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static final int w(CharSequence charSequence) {
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int x(CharSequence charSequence, String string, int i10, boolean z10) {
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        kotlin.jvm.internal.s.g(string, "string");
        return (z10 || !(charSequence instanceof String)) ? y(charSequence, string, i10, charSequence.length(), z10, false) : ((String) charSequence).indexOf(string, i10);
    }

    public static final int y(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        y9.d dVar;
        CharSequence charSequence3 = charSequence2;
        int i12 = i10;
        int i13 = i11;
        if (z11) {
            int iW = w(charSequence);
            if (i12 > iW) {
                i12 = iW;
            }
            if (i13 < 0) {
                i13 = 0;
            }
            y9.d.m.getClass();
            dVar = new y9.d(i12, i13, -1);
        } else {
            if (i12 < 0) {
                i12 = 0;
            }
            int length = charSequence.length();
            if (i13 > length) {
                i13 = length;
            }
            dVar = new y9.f(i12, i13);
        }
        boolean z12 = charSequence instanceof String;
        int i14 = dVar.l;
        int i15 = dVar.k;
        int i16 = dVar.f4030j;
        if (z12 && (charSequence3 instanceof String)) {
            if ((i14 > 0 && i16 <= i15) || (i14 < 0 && i15 <= i16)) {
                int i17 = i16;
                while (true) {
                    String str = (String) charSequence3;
                    if (!y.n(str, 0, z10, (String) charSequence, i17, str.length())) {
                        if (i17 == i15) {
                            break;
                        }
                        i17 += i14;
                    } else {
                        return i17;
                    }
                }
            }
        } else if ((i14 > 0 && i16 <= i15) || (i14 < 0 && i15 <= i16)) {
            int i18 = i16;
            while (!G(charSequence3, 0, charSequence, i18, charSequence3.length(), z10)) {
                if (i18 != i15) {
                    i18 += i14;
                    charSequence3 = charSequence2;
                }
            }
            return i18;
        }
        return -1;
    }

    public static int z(CharSequence charSequence, char c, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        return !(charSequence instanceof String) ? B(charSequence, new char[]{c}, i10, false) : ((String) charSequence).indexOf(c, i10);
    }
}
