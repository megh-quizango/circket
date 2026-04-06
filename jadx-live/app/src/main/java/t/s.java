package t;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import r.a0;
import r.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class s implements n, u.a, l {
    public final String b;
    public final boolean c;
    public final w d;
    public final u.r e;
    public boolean f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3633a = new Path();
    public final c g = new c();

    public s(w wVar, a0.a aVar, z.u uVar) {
        this.b = uVar.f4057a;
        this.c = uVar.d;
        this.d = wVar;
        u.r rVar = new u.r((List) uVar.c.b);
        this.e = rVar;
        aVar.g(rVar);
        rVar.a(this);
    }

    @Override // u.a
    public final void a() {
        this.f = false;
        this.d.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    @Override // t.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.util.List r6, java.util.List r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            r1 = r6
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r2 = r1.size()
            if (r0 >= r2) goto L41
            java.lang.Object r1 = r1.get(r0)
            t.d r1 = (t.d) r1
            boolean r2 = r1 instanceof t.u
            if (r2 == 0) goto L29
            r2 = r1
            t.u r2 = (t.u) r2
            z.y r3 = r2.c
            z.y r4 = z.y.f4063j
            if (r3 != r4) goto L29
            t.c r1 = r5.g
            java.util.ArrayList r1 = r1.f3595a
            r1.add(r2)
            r2.d(r5)
            goto L3e
        L29:
            boolean r2 = r1 instanceof t.r
            if (r2 == 0) goto L3e
            if (r7 != 0) goto L34
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L34:
            t.r r1 = (t.r) r1
            u.e r2 = r1.b
            r2.a(r5)
            r7.add(r1)
        L3e:
            int r0 = r0 + 1
            goto L2
        L41:
            u.r r6 = r5.e
            r6.m = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t.s.b(java.util.List, java.util.List):void");
    }

    @Override // x.g
    public final void d(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        e0.i.g(fVar, i10, arrayList, fVar2, this);
    }

    @Override // x.g
    public final void e(f0.c cVar, Object obj) {
        if (obj == a0.N) {
            this.e.k(cVar);
        }
    }

    @Override // t.d
    public final String getName() {
        return this.b;
    }

    @Override // t.n
    public final Path getPath() {
        boolean z10 = this.f;
        u.r rVar = this.e;
        Path path = this.f3633a;
        if (z10 && rVar.e == null) {
            return path;
        }
        path.reset();
        if (this.c) {
            this.f = true;
            return path;
        }
        Path path2 = (Path) rVar.f();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.g.a(path);
        this.f = true;
        return path;
    }
}
