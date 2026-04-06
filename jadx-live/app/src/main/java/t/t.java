package t;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import r.a0;
import r.w;
import u.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class t extends b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a0.a f3634q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f3635r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f3636s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final u.f f3637t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public x f3638u;

    /* JADX WARN: Illegal instructions before constructor call */
    public t(w wVar, a0.a aVar, z.x xVar) {
        int iOrdinal = xVar.g.ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = xVar.h.ordinal();
        super(wVar, aVar, cap, iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, xVar.f4061i, xVar.e, xVar.f, xVar.c, xVar.b);
        this.f3634q = aVar;
        this.f3635r = xVar.f4060a;
        this.f3636s = xVar.f4062j;
        u.e eVarA = xVar.d.a();
        this.f3637t = (u.f) eVarA;
        eVarA.a(this);
        aVar.g(eVarA);
    }

    @Override // t.b, t.f
    public final void c(Canvas canvas, Matrix matrix, int i10, e0.b bVar) {
        if (this.f3636s) {
            return;
        }
        u.f fVar = this.f3637t;
        int iM = fVar.m(fVar.b(), fVar.d());
        s.a aVar = this.f3593i;
        aVar.setColor(iM);
        x xVar = this.f3638u;
        if (xVar != null) {
            aVar.setColorFilter((ColorFilter) xVar.f());
        }
        super.c(canvas, matrix, i10, bVar);
    }

    @Override // t.b, x.g
    public final void e(f0.c cVar, Object obj) {
        super.e(cVar, obj);
        PointF pointF = a0.f2985a;
        u.f fVar = this.f3637t;
        if (obj == 2) {
            fVar.k(cVar);
            return;
        }
        if (obj == a0.I) {
            x xVar = this.f3638u;
            a0.a aVar = this.f3634q;
            if (xVar != null) {
                aVar.n(xVar);
            }
            x xVar2 = new x(cVar);
            this.f3638u = xVar2;
            xVar2.a(this);
            aVar.g(fVar);
        }
    }

    @Override // t.d
    public final String getName() {
        return this.f3635r;
    }
}
