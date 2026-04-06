package a0;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import r.a0;
import r.w;
import u.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends a {
    public final RectF D;
    public final s.a E;
    public final float[] F;
    public final Path G;
    public final f H;
    public x I;
    public x J;

    public i(w wVar, f fVar) {
        super(wVar, fVar);
        this.D = new RectF();
        s.a aVar = new s.a();
        this.E = aVar;
        this.F = new float[8];
        this.G = new Path();
        this.H = fVar;
        aVar.setAlpha(0);
        aVar.setStyle(Paint.Style.FILL);
        aVar.setColor(fVar.l);
    }

    @Override // a0.a, x.g
    public final void e(f0.c cVar, Object obj) {
        super.e(cVar, obj);
        if (obj == a0.I) {
            this.I = new x(cVar);
        } else if (obj == 1) {
            this.J = new x(cVar);
        }
    }

    @Override // a0.a, t.f
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        super.f(rectF, matrix, z10);
        f fVar = this.H;
        float f = fVar.f78j;
        float f8 = fVar.k;
        RectF rectF2 = this.D;
        rectF2.set(0.0f, 0.0f, f, f8);
        this.n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // a0.a
    public final void j(Canvas canvas, Matrix matrix, int i10, e0.b bVar) {
        f fVar = this.H;
        int iAlpha = Color.alpha(fVar.l);
        if (iAlpha == 0) {
            return;
        }
        x xVar = this.J;
        Integer num = xVar == null ? null : (Integer) xVar.f();
        s.a aVar = this.E;
        if (num != null) {
            aVar.setColor(num.intValue());
        } else {
            aVar.setColor(fVar.l);
        }
        int iIntValue = (int) ((((iAlpha / 255.0f) * (this.f70w.p == null ? 100 : ((Integer) r2.f()).intValue())) / 100.0f) * (i10 / 255.0f) * 255.0f);
        aVar.setAlpha(iIntValue);
        if (bVar == null || Color.alpha(bVar.d) <= 0) {
            aVar.clearShadowLayer();
        } else {
            aVar.setShadowLayer(Math.max(bVar.f1853a, Float.MIN_VALUE), bVar.b, bVar.c, bVar.d);
        }
        x xVar2 = this.I;
        if (xVar2 != null) {
            aVar.setColorFilter((ColorFilter) xVar2.f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f = fVar.f78j;
            fArr[2] = f;
            fArr[3] = 0.0f;
            fArr[4] = f;
            float f8 = fVar.k;
            fArr[5] = f8;
            fArr[6] = 0.0f;
            fArr[7] = f8;
            matrix.mapPoints(fArr);
            Path path = this.G;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, aVar);
        }
    }
}
