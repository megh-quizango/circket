package g9;

import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends a {
    public static Comparable b(Dp a9, Dp b) {
        s.g(a9, "a");
        s.g(b, "b");
        return a9.compareTo(b) >= 0 ? a9 : b;
    }
}
