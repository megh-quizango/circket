package androidx.compose.material3.internal;

import ba.a0;
import ba.j;
import ba.n;
import ba.o;
import ba.y;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CalendarModelKt {
    public static final int DaysInWeek = 7;
    public static final long MillisecondsIn24Hours = 86400000;

    public static final DateInputFormat datePatternAsInputFormat(String str) {
        String strI = a0.I(y.q(new o("y{1,4}").d("yyyy", new o("M{1,2}").d("MM", new o("d{1,2}").d("dd", new o("[^dMy/\\-.]").d("", str)))), "My", "M/y"), ".");
        n nVarA = o.a(new o("[/\\-.]"), strI);
        s.d(nVarA);
        j jVarA = nVarA.c.a(0);
        s.d(jVarA);
        int i10 = jVarA.b.f4030j;
        String strSubstring = strI.substring(i10, i10 + 1);
        s.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new DateInputFormat(strI, strSubstring.charAt(0));
    }
}
