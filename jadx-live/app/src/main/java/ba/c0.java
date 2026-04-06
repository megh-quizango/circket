package ba;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class c0 extends b0 {
    public static String T(int i10, String str) {
        kotlin.jvm.internal.s.g(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i10, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i10 > length) {
            i10 = length;
        }
        String strSubstring = str.substring(i10);
        kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static char U(CharSequence charSequence) {
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(a0.w(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String V(int i10, String str) {
        kotlin.jvm.internal.s.g(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i10, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i10 > length) {
            i10 = length;
        }
        String strSubstring = str.substring(0, i10);
        kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static void W(CharSequence charSequence, PersistentCollection.Builder destination) {
        kotlin.jvm.internal.s.g(charSequence, "<this>");
        kotlin.jvm.internal.s.g(destination, "destination");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            destination.add(Character.valueOf(charSequence.charAt(i10)));
        }
    }
}
