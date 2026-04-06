package ra;

import e9.a1;
import e9.e0;
import e9.m0;
import e9.t0;
import e9.v0;
import e9.z0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ta.u0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements p, ta.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3128a;
    public final u b;
    public final int c;
    public final List d;
    public final HashSet e;
    public final String[] f;
    public final p[] g;
    public final List[] h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f3129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f3130j;
    public final p[] k;
    public final d9.w l;

    public q(String serialName, u kind, int i10, List<? extends p> typeParameters, a builder) {
        kotlin.jvm.internal.s.g(serialName, "serialName");
        kotlin.jvm.internal.s.g(kind, "kind");
        kotlin.jvm.internal.s.g(typeParameters, "typeParameters");
        kotlin.jvm.internal.s.g(builder, "builder");
        this.f3128a = serialName;
        this.b = kind;
        this.c = i10;
        this.d = builder.b;
        ArrayList arrayList = builder.c;
        kotlin.jvm.internal.s.g(arrayList, "<this>");
        HashSet hashSet = new HashSet(z0.a(e0.n(arrayList, 12)));
        m0.Q(arrayList, hashSet);
        this.e = hashSet;
        int i11 = 0;
        this.f = (String[]) arrayList.toArray(new String[0]);
        this.g = u0.c(builder.e);
        this.h = (List[]) builder.f.toArray(new List[0]);
        ArrayList arrayList2 = builder.g;
        kotlin.jvm.internal.s.g(arrayList2, "<this>");
        boolean[] zArr = new boolean[arrayList2.size()];
        int size = arrayList2.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList2.get(i12);
            i12++;
            zArr[i11] = ((Boolean) obj).booleanValue();
            i11++;
        }
        this.f3129i = zArr;
        String[] strArr = this.f;
        kotlin.jvm.internal.s.g(strArr, "<this>");
        e9.u0 u0Var = new e9.u0(new aa.n(strArr, 4));
        ArrayList arrayList3 = new ArrayList(e0.n(u0Var, 10));
        Iterator it = u0Var.iterator();
        while (true) {
            v0 v0Var = (v0) it;
            if (!v0Var.f1923j.hasNext()) {
                this.f3130j = a1.i(arrayList3);
                this.k = u0.c(typeParameters);
                this.l = d9.m.b(new aa.n(this, 14));
                return;
            }
            t0 t0Var = (t0) v0Var.next();
            arrayList3.add(new d9.q(t0Var.b, Integer.valueOf(t0Var.f1919a)));
        }
    }

    @Override // ta.l
    public final Set a() {
        return this.e;
    }

    @Override // ra.p
    public final boolean b() {
        return false;
    }

    @Override // ra.p
    public final int c(String name) {
        kotlin.jvm.internal.s.g(name, "name");
        Integer num = (Integer) this.f3130j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // ra.p
    public final int d() {
        return this.c;
    }

    @Override // ra.p
    public final String e(int i10) {
        return this.f[i10];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            p pVar = (p) obj;
            if (this.f3128a.equals(pVar.h()) && Arrays.equals(this.k, ((q) obj).k)) {
                int iD = pVar.d();
                int i10 = this.c;
                if (i10 == iD) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        p[] pVarArr = this.g;
                        if (kotlin.jvm.internal.s.b(pVarArr[i11].h(), pVar.g(i11).h()) && kotlin.jvm.internal.s.b(pVarArr[i11].getKind(), pVar.g(i11).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ra.p
    public final List f(int i10) {
        return this.h[i10];
    }

    @Override // ra.p
    public final p g(int i10) {
        return this.g[i10];
    }

    @Override // ra.p
    public final List getAnnotations() {
        return this.d;
    }

    @Override // ra.p
    public final u getKind() {
        return this.b;
    }

    @Override // ra.p
    public final String h() {
        return this.f3128a;
    }

    public final int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // ra.p
    public final boolean i(int i10) {
        return this.f3129i[i10];
    }

    @Override // ra.p
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return m0.G(y9.h.h(0, this.c), ", ", this.f3128a.concat("("), ")", new aa.o(this, 12), 24);
    }
}
