package t;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import r.a0;
import r.w;
import u.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class j extends b {
    public x A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f3610q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f3611r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LongSparseArray f3612s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LongSparseArray f3613t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f3614u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final z.g f3615v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3616w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final u.j f3617x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final u.p f3618y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final u.p f3619z;

    /* JADX WARN: Illegal instructions before constructor call */
    public j(w wVar, a0.a aVar, z.f fVar) {
        int iOrdinal = fVar.h.ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = fVar.f4039i.ordinal();
        super(wVar, aVar, cap, iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, fVar.f4040j, fVar.d, fVar.g, fVar.k, fVar.l);
        this.f3612s = new LongSparseArray();
        this.f3613t = new LongSparseArray();
        this.f3614u = new RectF();
        this.f3610q = fVar.f4038a;
        this.f3615v = fVar.b;
        this.f3611r = fVar.m;
        this.f3616w = (int) (wVar.f3028j.b() / 32.0f);
        u.e eVarA = fVar.c.a();
        this.f3617x = (u.j) eVarA;
        eVarA.a(this);
        aVar.g(eVarA);
        u.e eVarA2 = fVar.e.a();
        this.f3618y = (u.p) eVarA2;
        eVarA2.a(this);
        aVar.g(eVarA2);
        u.e eVarA3 = fVar.f.a();
        this.f3619z = (u.p) eVarA3;
        eVarA3.a(this);
        aVar.g(eVarA3);
    }

    @Override // t.b, t.f
    public final void c(Canvas canvas, Matrix matrix, int i10, e0.b bVar) {
        Shader shader;
        Shader radialGradient;
        if (this.f3611r) {
            return;
        }
        f(this.f3614u, matrix, false);
        z.g gVar = this.f3615v;
        z.g gVar2 = z.g.f4041j;
        u.j jVar = this.f3617x;
        u.p pVar = this.f3619z;
        u.p pVar2 = this.f3618y;
        if (gVar == gVar2) {
            long jH = h();
            LongSparseArray longSparseArray = this.f3612s;
            shader = (LinearGradient) longSparseArray.get(jH);
            if (shader == null) {
                PointF pointF = (PointF) pVar2.f();
                PointF pointF2 = (PointF) pVar.f();
                z.d dVar = (z.d) jVar.f();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, g(dVar.b), dVar.f4036a, Shader.TileMode.CLAMP);
                longSparseArray.put(jH, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jH2 = h();
            LongSparseArray longSparseArray2 = this.f3613t;
            shader = (RadialGradient) longSparseArray2.get(jH2);
            if (shader == null) {
                PointF pointF3 = (PointF) pVar2.f();
                PointF pointF4 = (PointF) pVar.f();
                z.d dVar2 = (z.d) jVar.f();
                int[] iArrG = g(dVar2.b);
                float[] fArr = dVar2.f4036a;
                radialGradient = new RadialGradient(pointF3.x, pointF3.y, (float) Math.hypot(pointF4.x - r10, pointF4.y - r11), iArrG, fArr, Shader.TileMode.CLAMP);
                longSparseArray2.put(jH2, radialGradient);
                shader = radialGradient;
            }
        }
        this.f3593i.setShader(shader);
        super.c(canvas, matrix, i10, bVar);
    }

    @Override // t.b, x.g
    public final void e(f0.c cVar, Object obj) {
        super.e(cVar, obj);
        if (obj == a0.J) {
            x xVar = this.A;
            a0.a aVar = this.f;
            if (xVar != null) {
                aVar.n(xVar);
            }
            x xVar2 = new x(cVar);
            this.A = xVar2;
            xVar2.a(this);
            aVar.g(this.A);
        }
    }

    public final int[] g(int[] iArr) {
        x xVar = this.A;
        if (xVar != null) {
            Integer[] numArr = (Integer[]) xVar.f();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    @Override // t.d
    public final String getName() {
        return this.f3610q;
    }

    public final int h() {
        float f = this.f3618y.d;
        float f8 = this.f3616w;
        int iRound = Math.round(f * f8);
        int iRound2 = Math.round(this.f3619z.d * f8);
        int iRound3 = Math.round(this.f3617x.d * f8);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }
}
