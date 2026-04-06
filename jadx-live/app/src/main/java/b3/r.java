package b3;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f879a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends s {
        public final c c;

        public a(c cVar) {
            this.c = cVar;
        }

        @Override // b3.s
        public final void a(Matrix matrix, a3.a aVar, int i10, Canvas canvas) {
            float f;
            c cVar = this.c;
            float f8 = cVar.f;
            float f10 = cVar.g;
            RectF rectF = new RectF(cVar.b, cVar.c, cVar.d, cVar.e);
            Paint paint = aVar.b;
            boolean z10 = f10 < 0.0f;
            Path path = aVar.g;
            int[] iArr = a3.a.k;
            if (z10) {
                iArr[0] = 0;
                iArr[1] = aVar.f;
                iArr[2] = aVar.e;
                iArr[3] = aVar.d;
                f = 0.0f;
            } else {
                path.rewind();
                f = 0.0f;
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f8, f10);
                path.close();
                float f11 = -i10;
                rectF.inset(f11, f11);
                iArr[0] = 0;
                iArr[1] = aVar.d;
                iArr[2] = aVar.e;
                iArr[3] = aVar.f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= f) {
                return;
            }
            float f12 = 1.0f - (i10 / fWidth);
            float[] fArr = a3.a.l;
            fArr[1] = f12;
            fArr[2] = ((1.0f - f12) / 2.0f) + f12;
            paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF.height() / rectF.width());
            if (!z10) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.h);
            }
            canvas.drawArc(rectF, f8, f10, true, paint);
            canvas.restore();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b extends s {
        public final d c;
        public final float d;
        public final float e;

        public b(d dVar, float f, float f8) {
            this.c = dVar;
            this.d = f;
            this.e = f8;
        }

        @Override // b3.s
        public final void a(Matrix matrix, a3.a aVar, int i10, Canvas canvas) {
            d dVar = this.c;
            float f = dVar.c;
            float f8 = this.e;
            float f10 = dVar.b;
            float f11 = this.d;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f8, f10 - f11), 0.0f);
            Matrix matrix2 = this.f881a;
            matrix2.set(matrix);
            matrix2.preTranslate(f11, f8);
            matrix2.preRotate(b());
            aVar.getClass();
            rectF.bottom += i10;
            rectF.offset(0.0f, -i10);
            int i11 = aVar.f;
            int[] iArr = a3.a.f129i;
            iArr[0] = i11;
            iArr[1] = aVar.e;
            iArr[2] = aVar.d;
            Paint paint = aVar.c;
            float f12 = rectF.left;
            paint.setShader(new LinearGradient(f12, rectF.top, f12, rectF.bottom, iArr, a3.a.f130j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }

        public final float b() {
            d dVar = this.c;
            return (float) Math.toDegrees(Math.atan((dVar.c - this.e) / (dVar.b - this.d)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class c extends e {
        public static final RectF h = new RectF();
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public float f;
        public float g;

        public c(float f, float f8, float f10, float f11) {
            this.b = f;
            this.c = f8;
            this.d = f10;
            this.e = f11;
        }

        @Override // b3.r.e
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f880a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            float f = this.d;
            float f8 = this.e;
            RectF rectF = h;
            rectF.set(this.b, this.c, f, f8);
            path.arcTo(rectF, this.f, this.g, false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class d extends e {
        public float b;
        public float c;

        @Override // b3.r.e
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f880a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.b, this.c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f880a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public r() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f, float f8, float f10, float f11, float f12, float f13) {
        c cVar = new c(f, f8, f10, f11);
        cVar.f = f12;
        cVar.g = f13;
        this.g.add(cVar);
        a aVar = new a(cVar);
        float f14 = f12 + f13;
        boolean z10 = f13 < 0.0f;
        if (z10) {
            f12 = (f12 + 180.0f) % 360.0f;
        }
        float f15 = z10 ? (180.0f + f14) % 360.0f : f14;
        b(f12);
        this.h.add(aVar);
        this.e = f15;
        double d10 = f14;
        this.c = (((f10 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))) + ((f + f10) * 0.5f);
        this.d = (((f11 - f8) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))) + ((f8 + f11) * 0.5f);
    }

    public final void b(float f) {
        float f8 = this.e;
        if (f8 == f) {
            return;
        }
        float f10 = ((f - f8) + 360.0f) % 360.0f;
        if (f10 > 180.0f) {
            return;
        }
        float f11 = this.c;
        float f12 = this.d;
        c cVar = new c(f11, f12, f11, f12);
        cVar.f = this.e;
        cVar.g = f10;
        this.h.add(new a(cVar));
        this.e = f;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) arrayList.get(i10)).a(matrix, path);
        }
    }

    public final void d(float f, float f8) {
        d dVar = new d();
        dVar.b = f;
        dVar.c = f8;
        this.g.add(dVar);
        b bVar = new b(dVar, this.c, this.d);
        float fB = bVar.b() + 270.0f;
        float fB2 = bVar.b() + 270.0f;
        b(fB);
        this.h.add(bVar);
        this.e = fB2;
        this.c = f;
        this.d = f8;
    }

    public final void e(float f, float f8, float f10, float f11) {
        this.f879a = f;
        this.b = f8;
        this.c = f;
        this.d = f8;
        this.e = f10;
        this.f = (f10 + f11) % 360.0f;
        this.g.clear();
        this.h.clear();
    }

    public r(float f, float f8) {
        e(f, f8, 270.0f, 0.0f);
    }
}
