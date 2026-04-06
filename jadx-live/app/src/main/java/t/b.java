package t;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import r.a0;
import r.w;
import u.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements u.a, l, f {
    public final w e;
    public final a0.a f;
    public final float[] h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s.a f3593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u.i f3594j;
    public final u.k k;
    public final ArrayList l;
    public final u.i m;
    public x n;
    public u.e o;
    public float p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f3592a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final ArrayList g = new ArrayList();

    public b(w wVar, a0.a aVar, Paint.Cap cap, Paint.Join join, float f, y.d dVar, y.b bVar, List list, y.b bVar2) {
        s.a aVar2 = new s.a(1);
        this.f3593i = aVar2;
        this.p = 0.0f;
        this.e = wVar;
        this.f = aVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f);
        this.k = (u.k) dVar.a();
        this.f3594j = bVar.a();
        if (bVar2 == null) {
            this.m = null;
        } else {
            this.m = bVar2.a();
        }
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.l.add(((y.b) list.get(i10)).a());
        }
        aVar.g(this.k);
        aVar.g(this.f3594j);
        for (int i11 = 0; i11 < this.l.size(); i11++) {
            aVar.g((u.e) this.l.get(i11));
        }
        u.i iVar = this.m;
        if (iVar != null) {
            aVar.g(iVar);
        }
        this.k.a(this);
        this.f3594j.a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((u.e) this.l.get(i12)).a(this);
        }
        u.i iVar2 = this.m;
        if (iVar2 != null) {
            iVar2.a(this);
        }
        if (aVar.k() != null) {
            u.i iVarA = aVar.k().f4033a.a();
            this.o = iVarA;
            iVarA.a(this);
            aVar.g(this.o);
        }
    }

    @Override // u.a
    public final void a() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    @Override // t.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.util.List r8, java.util.List r9) {
        /*
            r7 = this;
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        La:
            z.y r3 = z.y.k
            if (r0 < 0) goto L22
            java.lang.Object r4 = r8.get(r0)
            t.d r4 = (t.d) r4
            boolean r5 = r4 instanceof t.u
            if (r5 == 0) goto L1f
            t.u r4 = (t.u) r4
            z.y r5 = r4.c
            if (r5 != r3) goto L1f
            r2 = r4
        L1f:
            int r0 = r0 + (-1)
            goto La
        L22:
            if (r2 == 0) goto L27
            r2.d(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
        L2d:
            java.util.ArrayList r0 = r7.g
            if (r8 < 0) goto L66
            java.lang.Object r4 = r9.get(r8)
            t.d r4 = (t.d) r4
            boolean r5 = r4 instanceof t.u
            if (r5 == 0) goto L51
            r5 = r4
            t.u r5 = (t.u) r5
            z.y r6 = r5.c
            if (r6 != r3) goto L51
            if (r1 == 0) goto L47
            r0.add(r1)
        L47:
            t.a r0 = new t.a
            r0.<init>(r5)
            r5.d(r7)
            r1 = r0
            goto L63
        L51:
            boolean r0 = r4 instanceof t.n
            if (r0 == 0) goto L63
            if (r1 != 0) goto L5c
            t.a r1 = new t.a
            r1.<init>(r2)
        L5c:
            java.util.ArrayList r0 = r1.f3591a
            t.n r4 = (t.n) r4
            r0.add(r4)
        L63:
            int r8 = r8 + (-1)
            goto L2d
        L66:
            if (r1 == 0) goto L6b
            r0.add(r1)
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t.b.b(java.util.List, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x020a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // t.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(android.graphics.Canvas r22, android.graphics.Matrix r23, int r24, e0.b r25) {
        /*
            Method dump skipped, instruction units count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t.b.c(android.graphics.Canvas, android.graphics.Matrix, int, e0.b):void");
    }

    @Override // x.g
    public final void d(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        e0.i.g(fVar, i10, arrayList, fVar2, this);
    }

    @Override // x.g
    public void e(f0.c cVar, Object obj) {
        PointF pointF = a0.f2985a;
        if (obj == 4) {
            this.k.k(cVar);
            return;
        }
        if (obj == a0.f2988q) {
            this.f3594j.k(cVar);
            return;
        }
        ColorFilter colorFilter = a0.I;
        a0.a aVar = this.f;
        if (obj == colorFilter) {
            x xVar = this.n;
            if (xVar != null) {
                aVar.n(xVar);
            }
            x xVar2 = new x(cVar);
            this.n = xVar2;
            xVar2.a(this);
            aVar.g(this.n);
            return;
        }
        if (obj == a0.e) {
            u.e eVar = this.o;
            if (eVar != null) {
                eVar.k(cVar);
                return;
            }
            x xVar3 = new x(cVar);
            this.o = xVar3;
            xVar3.a(this);
            aVar.g(this.o);
        }
    }

    @Override // t.f
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        ArrayList arrayList = this.g;
        RectF rectF2 = this.d;
        b0.g gVar = r.d.f3000a;
        Path path = this.b;
        path.reset();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            a aVar = (a) arrayList.get(i10);
            for (int i11 = 0; i11 < aVar.f3591a.size(); i11++) {
                path.addPath(((n) aVar.f3591a.get(i11)).getPath(), matrix);
            }
        }
        path.computeBounds(rectF2, false);
        float fM = this.f3594j.m() / 2.0f;
        rectF2.set(rectF2.left - fM, rectF2.top - fM, rectF2.right + fM, rectF2.bottom + fM);
        rectF.set(rectF2);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        b0.g gVar2 = r.d.f3000a;
    }
}
