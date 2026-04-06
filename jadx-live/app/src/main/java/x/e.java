package x;

import java.util.List;
import z.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3968a;
    public final char b;
    public final double c;
    public final String d;
    public final String e;

    public e(List<t> list, char c, double d, double d10, String str, String str2) {
        this.f3968a = list;
        this.b = c;
        this.c = d10;
        this.d = str;
        this.e = str2;
    }

    public static int a(char c, String str, String str2) {
        return str2.hashCode() + androidx.compose.foundation.b.d(c * 31, 31, str);
    }

    public final int hashCode() {
        return a(this.b, this.e, this.d);
    }
}
