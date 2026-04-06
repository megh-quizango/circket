package ta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class w0 implements ra.p, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3708a;
    public final z b;
    public final int c;
    public int d;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Object h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f3710j;
    public final Object k;

    public w0(String serialName, z zVar, int i10) {
        kotlin.jvm.internal.s.g(serialName, "serialName");
        this.f3708a = serialName;
        this.b = zVar;
        this.c = i10;
        this.d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i12 = this.c;
        this.f = new List[i12];
        this.g = new boolean[i12];
        this.h = e9.q0.f1917j;
        d9.n nVar = d9.n.f1828j;
        final int i13 = 0;
        this.f3709i = d9.m.a(nVar, new s9.a(this) { // from class: ta.v0
            public final /* synthetic */ w0 k;

            {
                this.k = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [d9.l, java.lang.Object] */
            @Override // s9.a
            public final Object invoke() {
                pa.b[] bVarArrChildSerializers;
                ArrayList arrayList;
                pa.b[] bVarArrTypeParametersSerializers;
                switch (i13) {
                    case 0:
                        z zVar2 = this.k.b;
                        return (zVar2 == null || (bVarArrChildSerializers = zVar2.childSerializers()) == null) ? u0.b : bVarArrChildSerializers;
                    case 1:
                        z zVar3 = this.k.b;
                        if (zVar3 == null || (bVarArrTypeParametersSerializers = zVar3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(bVarArrTypeParametersSerializers.length);
                            for (pa.b bVar : bVarArrTypeParametersSerializers) {
                                arrayList.add(bVar.getDescriptor());
                            }
                        }
                        return u0.c(arrayList);
                    default:
                        w0 w0Var = this.k;
                        return Integer.valueOf(u0.d(w0Var, (ra.p[]) w0Var.f3710j.getValue()));
                }
            }
        });
        final int i14 = 1;
        this.f3710j = d9.m.a(nVar, new s9.a(this) { // from class: ta.v0
            public final /* synthetic */ w0 k;

            {
                this.k = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [d9.l, java.lang.Object] */
            @Override // s9.a
            public final Object invoke() {
                pa.b[] bVarArrChildSerializers;
                ArrayList arrayList;
                pa.b[] bVarArrTypeParametersSerializers;
                switch (i14) {
                    case 0:
                        z zVar2 = this.k.b;
                        return (zVar2 == null || (bVarArrChildSerializers = zVar2.childSerializers()) == null) ? u0.b : bVarArrChildSerializers;
                    case 1:
                        z zVar3 = this.k.b;
                        if (zVar3 == null || (bVarArrTypeParametersSerializers = zVar3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(bVarArrTypeParametersSerializers.length);
                            for (pa.b bVar : bVarArrTypeParametersSerializers) {
                                arrayList.add(bVar.getDescriptor());
                            }
                        }
                        return u0.c(arrayList);
                    default:
                        w0 w0Var = this.k;
                        return Integer.valueOf(u0.d(w0Var, (ra.p[]) w0Var.f3710j.getValue()));
                }
            }
        });
        final int i15 = 2;
        this.k = d9.m.a(nVar, new s9.a(this) { // from class: ta.v0
            public final /* synthetic */ w0 k;

            {
                this.k = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [d9.l, java.lang.Object] */
            @Override // s9.a
            public final Object invoke() {
                pa.b[] bVarArrChildSerializers;
                ArrayList arrayList;
                pa.b[] bVarArrTypeParametersSerializers;
                switch (i15) {
                    case 0:
                        z zVar2 = this.k.b;
                        return (zVar2 == null || (bVarArrChildSerializers = zVar2.childSerializers()) == null) ? u0.b : bVarArrChildSerializers;
                    case 1:
                        z zVar3 = this.k.b;
                        if (zVar3 == null || (bVarArrTypeParametersSerializers = zVar3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(bVarArrTypeParametersSerializers.length);
                            for (pa.b bVar : bVarArrTypeParametersSerializers) {
                                arrayList.add(bVar.getDescriptor());
                            }
                        }
                        return u0.c(arrayList);
                    default:
                        w0 w0Var = this.k;
                        return Integer.valueOf(u0.d(w0Var, (ra.p[]) w0Var.f3710j.getValue()));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // ta.l
    public final Set a() {
        return this.h.keySet();
    }

    @Override // ra.p
    public final boolean b() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // ra.p
    public final int c(String name) {
        kotlin.jvm.internal.s.g(name, "name");
        Integer num = (Integer) this.h.get(name);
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
        return this.e[i10];
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [d9.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [d9.l, java.lang.Object] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w0) {
            ra.p pVar = (ra.p) obj;
            if (kotlin.jvm.internal.s.b(this.f3708a, pVar.h()) && Arrays.equals((ra.p[]) this.f3710j.getValue(), (ra.p[]) ((w0) obj).f3710j.getValue())) {
                int iD = pVar.d();
                int i10 = this.c;
                if (i10 == iD) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (kotlin.jvm.internal.s.b(g(i11).h(), pVar.g(i11).h()) && kotlin.jvm.internal.s.b(g(i11).getKind(), pVar.g(i11).getKind())) {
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
        List list = this.f[i10];
        return list == null ? e9.p0.f1915j : list;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d9.l, java.lang.Object] */
    @Override // ra.p
    public ra.p g(int i10) {
        return ((pa.b[]) this.f3709i.getValue())[i10].getDescriptor();
    }

    @Override // ra.p
    public final List getAnnotations() {
        return e9.p0.f1915j;
    }

    @Override // ra.p
    public ra.u getKind() {
        return ra.v.f3134a;
    }

    @Override // ra.p
    public final String h() {
        return this.f3708a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d9.l, java.lang.Object] */
    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // ra.p
    public final boolean i(int i10) {
        return this.g[i10];
    }

    @Override // ra.p
    public boolean isInline() {
        return false;
    }

    public final void j(String name, boolean z10) {
        kotlin.jvm.internal.s.g(name, "name");
        int i10 = this.d + 1;
        this.d = i10;
        String[] strArr = this.e;
        strArr[i10] = name;
        this.g[i10] = z10;
        this.f[i10] = null;
        if (i10 == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                map.put(strArr[i11], Integer.valueOf(i11));
            }
            this.h = map;
        }
    }

    public String toString() {
        return e9.m0.G(y9.h.h(0, this.c), ", ", androidx.compose.foundation.b.n('(', this.f3708a, new StringBuilder()), ")", new aa.o(this, 14), 24);
    }

    public /* synthetic */ w0(String str, z zVar, int i10, int i11, kotlin.jvm.internal.k kVar) {
        this(str, (i11 & 2) != 0 ? null : zVar, i10);
    }
}
