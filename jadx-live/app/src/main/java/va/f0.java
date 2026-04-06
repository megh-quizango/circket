package va;

import d9.n0;
import java.util.Set;
import ta.m1;
import ta.p1;
import ta.s1;
import ta.v1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f3921a;

    static {
        kotlin.jvm.internal.s.g(d9.e0.k, "<this>");
        kotlin.jvm.internal.s.g(d9.i0.k, "<this>");
        kotlin.jvm.internal.s.g(d9.a0.k, "<this>");
        kotlin.jvm.internal.s.g(n0.k, "<this>");
        f3921a = e9.a0.L(new ra.p[]{p1.b, s1.b, m1.b, v1.b});
    }

    public static final boolean a(ra.p pVar) {
        kotlin.jvm.internal.s.g(pVar, "<this>");
        return pVar.isInline() && f3921a.contains(pVar);
    }
}
