package okhttp3.internal.idn;

import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class IdnaMappingTableKt {
    public static final int binarySearch(int i10, int i11, c compare) {
        s.g(compare, "compare");
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) / 2;
            int iIntValue = ((Number) compare.invoke(Integer.valueOf(i13))).intValue();
            if (iIntValue < 0) {
                i12 = i13 - 1;
            } else {
                if (iIntValue <= 0) {
                    return i13;
                }
                i10 = i13 + 1;
            }
        }
        return (-i10) - 1;
    }

    public static final int read14BitInt(String str, int i10) {
        s.g(str, "<this>");
        char cCharAt = str.charAt(i10);
        return (cCharAt << 7) + str.charAt(i10 + 1);
    }
}
