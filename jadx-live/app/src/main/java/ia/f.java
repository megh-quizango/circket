package ia;

import d9.r0;
import e9.m0;
import ea.c0;
import ea.d0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f implements o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i9.j f2345j;
    public final int k;
    public final ga.a l;

    public f(i9.j jVar, int i10, ga.a aVar) {
        this.f2345j = jVar;
        this.k = i10;
        this.l = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // ia.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ha.j b(i9.j r5, int r6, ga.a r7) {
        /*
            r4 = this;
            i9.j r0 = r4.f2345j
            i9.j r5 = r5.plus(r0)
            ga.a r1 = ga.a.f2184j
            ga.a r2 = r4.l
            int r3 = r4.k
            if (r7 == r1) goto Lf
            goto L26
        Lf:
            r7 = -3
            if (r3 != r7) goto L13
            goto L25
        L13:
            if (r6 != r7) goto L17
        L15:
            r6 = r3
            goto L25
        L17:
            r7 = -2
            if (r3 != r7) goto L1b
            goto L25
        L1b:
            if (r6 != r7) goto L1e
            goto L15
        L1e:
            int r6 = r6 + r3
            if (r6 < 0) goto L22
            goto L25
        L22:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L25:
            r7 = r2
        L26:
            boolean r0 = kotlin.jvm.internal.s.b(r5, r0)
            if (r0 == 0) goto L31
            if (r6 != r3) goto L31
            if (r7 != r2) goto L31
            return r4
        L31:
            ia.f r5 = r4.f(r5, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ia.f.b(i9.j, int, ga.a):ha.j");
    }

    @Override // ha.j
    public Object collect(ha.k kVar, i9.e eVar) throws Throwable {
        Object objB = com.bumptech.glide.d.B(new ga.p(kVar, this, (i9.e) null), eVar);
        return objB == j9.a.f2417j ? objB : r0.f1833a;
    }

    public String d() {
        return null;
    }

    public abstract Object e(ga.w wVar, i9.e eVar);

    public abstract f f(i9.j jVar, int i10, ga.a aVar);

    public ha.j g() {
        return null;
    }

    public ga.y h(c0 c0Var) {
        int i10 = this.k;
        if (i10 == -3) {
            i10 = -2;
        }
        d0 d0Var = d0.l;
        s9.e eVar = new e(this, null, 0);
        ga.v vVar = new ga.v(ea.x.b(c0Var, this.f2345j), com.bumptech.glide.d.a(i10, 4, this.l));
        vVar.c0(d0Var, vVar, eVar);
        return vVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        i9.k kVar = i9.k.f2339j;
        i9.j jVar = this.f2345j;
        if (jVar != kVar) {
            arrayList.add("context=" + jVar);
        }
        int i10 = this.k;
        if (i10 != -3) {
            arrayList.add("capacity=" + i10);
        }
        ga.a aVar = ga.a.f2184j;
        ga.a aVar2 = this.l;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return androidx.compose.foundation.b.n(']', m0.G(arrayList, ", ", null, null, null, 62), sb);
    }
}
