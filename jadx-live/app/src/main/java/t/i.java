package t;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.List;
import r.a0;
import r.w;
import u.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class i implements f, u.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3603a;
    public final boolean b;
    public final a0.a c;
    public final LongSparseArray d = new LongSparseArray();
    public final LongSparseArray e = new LongSparseArray();
    public final Path f;
    public final s.a g;
    public final RectF h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3604i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z.g f3605j;
    public final u.j k;
    public final u.k l;
    public final u.p m;
    public final u.p n;
    public x o;
    public x p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final w f3606q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3607r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u.e f3608s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f3609t;

    public i(w wVar, r.i iVar, a0.a aVar, z.e eVar) {
        Path path = new Path();
        this.f = path;
        this.g = new s.a(1);
        this.h = new RectF();
        this.f3604i = new ArrayList();
        this.f3609t = 0.0f;
        this.c = aVar;
        this.f3603a = eVar.g;
        this.b = eVar.h;
        this.f3606q = wVar;
        this.f3605j = eVar.f4037a;
        path.setFillType(eVar.b);
        this.f3607r = (int) (iVar.b() / 32.0f);
        u.e eVarA = eVar.c.a();
        this.k = (u.j) eVarA;
        eVarA.a(this);
        aVar.g(eVarA);
        u.e eVarA2 = eVar.d.a();
        this.l = (u.k) eVarA2;
        eVarA2.a(this);
        aVar.g(eVarA2);
        u.e eVarA3 = eVar.e.a();
        this.m = (u.p) eVarA3;
        eVarA3.a(this);
        aVar.g(eVarA3);
        u.e eVarA4 = eVar.f.a();
        this.n = (u.p) eVarA4;
        eVarA4.a(this);
        aVar.g(eVarA4);
        if (aVar.k() != null) {
            u.i iVarA = aVar.k().f4033a.a();
            this.f3608s = iVarA;
            iVarA.a(this);
            aVar.g(this.f3608s);
        }
    }

    @Override // u.a
    public final void a() {
        this.f3606q.invalidateSelf();
    }

    @Override // t.d
    public final void b(List list, List list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            d dVar = (d) list2.get(i10);
            if (dVar instanceof n) {
                this.f3604i.add((n) dVar);
            }
        }
    }

    @Override // t.f
    public final void c(Canvas canvas, Matrix matrix, int i10, e0.b bVar) {
        float f;
        Shader linearGradient;
        float[] fArr;
        int[] iArr;
        float[] fArr2;
        int[] iArr2;
        u.j jVar = this.k;
        u.p pVar = this.n;
        u.p pVar2 = this.m;
        ArrayList arrayList = this.f3604i;
        Path path = this.f;
        s.a aVar = this.g;
        if (this.b) {
            return;
        }
        b0.g gVar = r.d.f3000a;
        path.reset();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            path.addPath(((n) arrayList.get(i11)).getPath(), matrix);
        }
        path.computeBounds(this.h, false);
        if (this.f3605j == z.g.f4041j) {
            int iH = h();
            LongSparseArray longSparseArray = this.d;
            f = 0.0f;
            long j10 = iH;
            linearGradient = (LinearGradient) longSparseArray.get(j10);
            if (linearGradient == null) {
                PointF pointF = (PointF) pVar2.f();
                PointF pointF2 = (PointF) pVar.f();
                z.d dVar = (z.d) jVar.f();
                int[] iArrG = g(dVar.b);
                float[] fArr3 = dVar.f4036a;
                if (iArrG.length < 2) {
                    iArr2 = new int[]{iArrG[0], iArrG[0]};
                    fArr2 = new float[]{0.0f, 1.0f};
                } else {
                    fArr2 = fArr3;
                    iArr2 = iArrG;
                }
                linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, iArr2, fArr2, Shader.TileMode.CLAMP);
                longSparseArray.put(j10, linearGradient);
            }
        } else {
            f = 0.0f;
            int iH2 = h();
            LongSparseArray longSparseArray2 = this.e;
            long j11 = iH2;
            linearGradient = (RadialGradient) longSparseArray2.get(j11);
            if (linearGradient == null) {
                PointF pointF3 = (PointF) pVar2.f();
                PointF pointF4 = (PointF) pVar.f();
                z.d dVar2 = (z.d) jVar.f();
                int[] iArrG2 = g(dVar2.b);
                float[] fArr4 = dVar2.f4036a;
                if (iArrG2.length < 2) {
                    iArr = new int[]{iArrG2[0], iArrG2[0]};
                    fArr = new float[]{0.0f, 1.0f};
                } else {
                    fArr = fArr4;
                    iArr = iArrG2;
                }
                float f8 = pointF3.x;
                float f10 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f8, pointF4.y - f10);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                RadialGradient radialGradient = new RadialGradient(f8, f10, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
                longSparseArray2.put(j11, radialGradient);
                linearGradient = radialGradient;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        aVar.setShader(linearGradient);
        x xVar = this.o;
        if (xVar != null) {
            aVar.setColorFilter((ColorFilter) xVar.f());
        }
        u.e eVar = this.f3608s;
        if (eVar != null) {
            float fFloatValue = ((Float) eVar.f()).floatValue();
            if (fFloatValue == f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.f3609t) {
                aVar.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f3609t = fFloatValue;
        }
        float fIntValue = ((Integer) this.l.f()).intValue() / 100.0f;
        aVar.setAlpha(e0.i.c((int) (i10 * fIntValue)));
        if (bVar != null) {
            bVar.a((int) (fIntValue * 255.0f), aVar);
        }
        canvas.drawPath(path, aVar);
        b0.g gVar2 = r.d.f3000a;
    }

    @Override // x.g
    public final void d(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        e0.i.g(fVar, i10, arrayList, fVar2, this);
    }

    @Override // x.g
    public final void e(f0.c cVar, Object obj) {
        PointF pointF = a0.f2985a;
        if (obj == 4) {
            this.l.k(cVar);
            return;
        }
        ColorFilter colorFilter = a0.I;
        a0.a aVar = this.c;
        if (obj == colorFilter) {
            x xVar = this.o;
            if (xVar != null) {
                aVar.n(xVar);
            }
            x xVar2 = new x(cVar);
            this.o = xVar2;
            xVar2.a(this);
            aVar.g(this.o);
            return;
        }
        if (obj == a0.J) {
            x xVar3 = this.p;
            if (xVar3 != null) {
                aVar.n(xVar3);
            }
            this.d.clear();
            this.e.clear();
            x xVar4 = new x(cVar);
            this.p = xVar4;
            xVar4.a(this);
            aVar.g(this.p);
            return;
        }
        if (obj == a0.e) {
            u.e eVar = this.f3608s;
            if (eVar != null) {
                eVar.k(cVar);
                return;
            }
            x xVar5 = new x(cVar);
            this.f3608s = xVar5;
            xVar5.a(this);
            aVar.g(this.f3608s);
        }
    }

    @Override // t.f
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f3604i;
            if (i10 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((n) arrayList.get(i10)).getPath(), matrix);
                i10++;
            }
        }
    }

    public final int[] g(int[] iArr) {
        x xVar = this.p;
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
        return this.f3603a;
    }

    public final int h() {
        float f = this.m.d;
        float f8 = this.f3607r;
        int iRound = Math.round(f * f8);
        int iRound2 = Math.round(this.n.d * f8);
        int iRound3 = Math.round(this.k.d * f8);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }
}
