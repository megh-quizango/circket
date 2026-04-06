package a0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import e0.j;
import java.util.HashMap;
import r.a0;
import r.w;
import r.y;
import u.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends a {
    public final s.a D;
    public final Rect E;
    public final Rect F;
    public final RectF G;
    public final y H;
    public x I;
    public x J;
    public final u.h K;
    public e0.j L;
    public j.a M;

    public c(w wVar, f fVar) {
        super(wVar, fVar);
        this.D = new s.a(3);
        this.E = new Rect();
        this.F = new Rect();
        this.G = new RectF();
        String str = fVar.g;
        r.i iVar = wVar.f3028j;
        this.H = iVar == null ? null : (y) ((HashMap) iVar.c()).get(str);
        c0.i iVar2 = this.p.f86x;
        if (iVar2 != null) {
            this.K = new u.h(this, this, iVar2);
        }
    }

    @Override // a0.a, x.g
    public final void e(f0.c cVar, Object obj) {
        super.e(cVar, obj);
        if (obj == a0.I) {
            this.I = new x(cVar);
            return;
        }
        if (obj == a0.L) {
            this.J = new x(cVar);
            return;
        }
        u.h hVar = this.K;
        if (obj == 5 && hVar != null) {
            hVar.c.k(cVar);
            return;
        }
        if (obj == a0.E && hVar != null) {
            hVar.c(cVar);
            return;
        }
        if (obj == a0.F && hVar != null) {
            hVar.e.k(cVar);
            return;
        }
        if (obj == a0.G && hVar != null) {
            hVar.f.k(cVar);
        } else {
            if (obj != a0.H || hVar == null) {
                return;
            }
            hVar.g.k(cVar);
        }
    }

    @Override // a0.a, t.f
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        Bitmap bitmapR;
        super.f(rectF, matrix, z10);
        y yVar = this.H;
        if (yVar != null) {
            int i10 = yVar.b;
            int i11 = yVar.f3040a;
            float fC = e0.l.c();
            if (this.o.f3036x || (bitmapR = r()) == null) {
                rectF.set(0.0f, 0.0f, i11 * fC, i10 * fC);
            } else {
                rectF.set(0.0f, 0.0f, bitmapR.getWidth() * fC, bitmapR.getHeight() * fC);
            }
            this.n.mapRect(rectF);
        }
    }

    @Override // a0.a
    public final void j(Canvas canvas, Matrix matrix, int i10, e0.b bVar) {
        y yVar;
        Bitmap bitmapR = r();
        if (bitmapR == null || bitmapR.isRecycled() || (yVar = this.H) == null) {
            return;
        }
        float fC = e0.l.c();
        s.a aVar = this.D;
        aVar.setAlpha(i10);
        x xVar = this.I;
        if (xVar != null) {
            aVar.setColorFilter((ColorFilter) xVar.f());
        }
        u.h hVar = this.K;
        if (hVar != null) {
            bVar = hVar.b(matrix, i10);
        }
        int width = bitmapR.getWidth();
        int height = bitmapR.getHeight();
        Rect rect = this.E;
        rect.set(0, 0, width, height);
        boolean z10 = this.o.f3036x;
        Rect rect2 = this.F;
        if (z10) {
            rect2.set(0, 0, (int) (yVar.f3040a * fC), (int) (yVar.b * fC));
        } else {
            rect2.set(0, 0, (int) (bitmapR.getWidth() * fC), (int) (bitmapR.getHeight() * fC));
        }
        boolean z11 = bVar != null;
        if (z11) {
            if (this.L == null) {
                this.L = new e0.j();
            }
            if (this.M == null) {
                this.M = new j.a();
            }
            j.a aVar2 = this.M;
            aVar2.f1879a = 255;
            aVar2.b = null;
            bVar.getClass();
            e0.b bVar2 = new e0.b(bVar);
            aVar2.b = bVar2;
            bVar2.b(i10);
            float f = rect2.left;
            float f8 = rect2.top;
            float f10 = rect2.right;
            float f11 = rect2.bottom;
            RectF rectF = this.G;
            rectF.set(f, f8, f10, f11);
            matrix.mapRect(rectF);
            canvas = this.L.e(canvas, rectF, this.M);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapR, rect, rect2, aVar);
        if (z11) {
            this.L.c();
            if (this.L.c == 4) {
                return;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap r() {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.c.r():android.graphics.Bitmap");
    }
}
