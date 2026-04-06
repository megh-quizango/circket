package t;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import r.a0;
import r.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class p implements u.a, l, n {
    public final String c;
    public final boolean d;
    public final w e;
    public final u.e f;
    public final u.e g;
    public final u.i h;
    public boolean k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3626a = new Path();
    public final RectF b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f3627i = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u.e f3628j = null;

    public p(w wVar, a0.a aVar, z.o oVar) {
        this.c = oVar.f4051a;
        this.d = oVar.e;
        this.e = wVar;
        u.e eVarA = oVar.b.a();
        this.f = eVarA;
        u.e eVarA2 = oVar.c.a();
        this.g = eVarA2;
        u.i iVarA = oVar.d.a();
        this.h = iVarA;
        aVar.g(eVarA);
        aVar.g(eVarA2);
        aVar.g(iVarA);
        eVarA.a(this);
        eVarA2.a(this);
        iVarA.a(this);
    }

    @Override // u.a
    public final void a() {
        this.k = false;
        this.e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    @Override // t.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.util.List r5, java.util.List r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            r0 = r5
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            if (r6 >= r1) goto L35
            java.lang.Object r0 = r0.get(r6)
            t.d r0 = (t.d) r0
            boolean r1 = r0 instanceof t.u
            if (r1 == 0) goto L28
            r1 = r0
            t.u r1 = (t.u) r1
            z.y r2 = r1.c
            z.y r3 = z.y.f4063j
            if (r2 != r3) goto L28
            t.c r0 = r4.f3627i
            java.util.ArrayList r0 = r0.f3595a
            r0.add(r1)
            r1.d(r4)
            goto L32
        L28:
            boolean r1 = r0 instanceof t.r
            if (r1 == 0) goto L32
            t.r r0 = (t.r) r0
            u.e r0 = r0.b
            r4.f3628j = r0
        L32:
            int r6 = r6 + 1
            goto L1
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t.p.b(java.util.List, java.util.List):void");
    }

    @Override // x.g
    public final void d(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        e0.i.g(fVar, i10, arrayList, fVar2, this);
    }

    @Override // x.g
    public final void e(f0.c cVar, Object obj) {
        if (obj == a0.g) {
            this.g.k(cVar);
        } else if (obj == a0.f2986i) {
            this.f.k(cVar);
        } else if (obj == a0.h) {
            this.h.k(cVar);
        }
    }

    @Override // t.d
    public final String getName() {
        return this.c;
    }

    @Override // t.n
    public final Path getPath() {
        float f;
        u.e eVar;
        boolean z10 = this.k;
        Path path = this.f3626a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.d) {
            this.k = true;
            return path;
        }
        PointF pointF = (PointF) this.g.f();
        float f8 = pointF.x / 2.0f;
        float f10 = pointF.y / 2.0f;
        u.i iVar = this.h;
        float fM = iVar == null ? 0.0f : iVar.m();
        if (fM == 0.0f && (eVar = this.f3628j) != null) {
            fM = Math.min(((Float) eVar.f()).floatValue(), Math.min(f8, f10));
        }
        float fMin = Math.min(f8, f10);
        if (fM > fMin) {
            fM = fMin;
        }
        PointF pointF2 = (PointF) this.f.f();
        path.moveTo(pointF2.x + f8, (pointF2.y - f10) + fM);
        path.lineTo(pointF2.x + f8, (pointF2.y + f10) - fM);
        RectF rectF = this.b;
        if (fM > 0.0f) {
            float f11 = pointF2.x + f8;
            float f12 = fM * 2.0f;
            f = 2.0f;
            float f13 = pointF2.y + f10;
            rectF.set(f11 - f12, f13 - f12, f11, f13);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        } else {
            f = 2.0f;
        }
        path.lineTo((pointF2.x - f8) + fM, pointF2.y + f10);
        if (fM > 0.0f) {
            float f14 = pointF2.x - f8;
            float f15 = pointF2.y + f10;
            float f16 = fM * f;
            rectF.set(f14, f15 - f16, f16 + f14, f15);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(pointF2.x - f8, (pointF2.y - f10) + fM);
        if (fM > 0.0f) {
            float f17 = pointF2.x - f8;
            float f18 = pointF2.y - f10;
            float f19 = fM * f;
            rectF.set(f17, f18, f17 + f19, f19 + f18);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x + f8) - fM, pointF2.y - f10);
        if (fM > 0.0f) {
            float f20 = pointF2.x + f8;
            float f21 = fM * f;
            float f22 = pointF2.y - f10;
            rectF.set(f20 - f21, f22, f20, f21 + f22);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.f3627i.a(path);
        this.k = true;
        return path;
    }
}
