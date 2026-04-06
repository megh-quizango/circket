package u;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import r.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class w {
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    public e l;
    public e m;
    public e n;
    public e o;
    public e p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i f3734q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i f3735r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i f3736s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i f3737t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i f3738u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public e f3739v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e f3740w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f3741x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f3731a = new Matrix();
    public float f = Float.NaN;
    public float g = Float.NaN;
    public float h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3732i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3733j = 1.0f;
    public boolean k = true;

    public w(y.n nVar) {
        y.e eVar = nVar.f4003a;
        this.l = eVar == null ? null : eVar.a();
        y.o oVar = nVar.b;
        this.m = oVar == null ? null : oVar.a();
        y.g gVar = nVar.c;
        this.n = gVar == null ? null : gVar.a();
        y.b bVar = nVar.d;
        this.o = bVar == null ? null : bVar.a();
        y.b bVar2 = nVar.f;
        this.f3734q = bVar2 == null ? null : bVar2.a();
        this.f3741x = nVar.m;
        y.b bVar3 = nVar.h;
        this.f3736s = bVar3 == null ? null : bVar3.a();
        y.b bVar4 = nVar.f4004i;
        this.f3737t = bVar4 == null ? null : bVar4.a();
        y.b bVar5 = nVar.f4005j;
        this.f3738u = bVar5 == null ? null : bVar5.a();
        if (this.f3734q != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        y.b bVar6 = nVar.g;
        this.f3735r = bVar6 == null ? null : bVar6.a();
        y.d dVar = nVar.e;
        if (dVar != null) {
            this.p = dVar.a();
        }
        y.b bVar7 = nVar.k;
        if (bVar7 != null) {
            this.f3739v = bVar7.a();
        } else {
            this.f3739v = null;
        }
        y.b bVar8 = nVar.l;
        if (bVar8 != null) {
            this.f3740w = bVar8.a();
        } else {
            this.f3740w = null;
        }
    }

    public final void a(a0.a aVar) {
        aVar.g(this.p);
        aVar.g(this.f3739v);
        aVar.g(this.f3740w);
        aVar.g(this.l);
        aVar.g(this.m);
        aVar.g(this.n);
        aVar.g(this.o);
        aVar.g(this.f3734q);
        aVar.g(this.f3735r);
        aVar.g(this.f3736s);
        aVar.g(this.f3737t);
        aVar.g(this.f3738u);
    }

    public final void b(a aVar) {
        e eVar = this.p;
        if (eVar != null) {
            eVar.a(aVar);
        }
        e eVar2 = this.f3739v;
        if (eVar2 != null) {
            eVar2.a(aVar);
        }
        e eVar3 = this.f3740w;
        if (eVar3 != null) {
            eVar3.a(aVar);
        }
        e eVar4 = this.l;
        if (eVar4 != null) {
            eVar4.a(aVar);
        }
        e eVar5 = this.m;
        if (eVar5 != null) {
            eVar5.a(aVar);
        }
        e eVar6 = this.n;
        if (eVar6 != null) {
            eVar6.a(aVar);
        }
        e eVar7 = this.o;
        if (eVar7 != null) {
            eVar7.a(aVar);
        }
        i iVar = this.f3734q;
        if (iVar != null) {
            iVar.a(aVar);
        }
        i iVar2 = this.f3735r;
        if (iVar2 != null) {
            iVar2.a(aVar);
        }
        i iVar3 = this.f3736s;
        if (iVar3 != null) {
            iVar3.a(aVar);
            this.f3736s.a(new v(this, 0));
        }
        i iVar4 = this.f3737t;
        if (iVar4 != null) {
            iVar4.a(aVar);
            this.f3737t.a(new v(this, 1));
        }
        i iVar5 = this.f3738u;
        if (iVar5 != null) {
            iVar5.a(aVar);
            this.f3738u.a(new v(this, 2));
        }
    }

    public final boolean c(f0.c cVar, Object obj) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == a0.f2985a) {
            e eVar = this.l;
            if (eVar == null) {
                this.l = new x(cVar, new PointF());
                return true;
            }
            eVar.k(cVar);
            return true;
        }
        if (obj == a0.b) {
            e eVar2 = this.m;
            if (eVar2 == null) {
                this.m = new x(cVar, new PointF());
                return true;
            }
            eVar2.k(cVar);
            return true;
        }
        if (obj == a0.c) {
            e eVar3 = this.m;
            if (eVar3 instanceof s) {
                ((s) eVar3).m = cVar;
                return true;
            }
        }
        if (obj == a0.d) {
            e eVar4 = this.m;
            if (eVar4 instanceof s) {
                ((s) eVar4).n = cVar;
                return true;
            }
        }
        if (obj == a0.f2987j) {
            e eVar5 = this.n;
            if (eVar5 == null) {
                this.n = new x(cVar, new f0.d());
                return true;
            }
            eVar5.k(cVar);
            return true;
        }
        if (obj == a0.k) {
            e eVar6 = this.o;
            if (eVar6 == null) {
                this.o = new x(cVar, fValueOf2);
                return true;
            }
            eVar6.k(cVar);
            return true;
        }
        if (obj == 3) {
            e eVar7 = this.p;
            if (eVar7 == null) {
                this.p = new x(cVar, 100);
                return true;
            }
            eVar7.k(cVar);
            return true;
        }
        if (obj == a0.A) {
            e eVar8 = this.f3739v;
            if (eVar8 == null) {
                this.f3739v = new x(cVar, fValueOf);
                return true;
            }
            eVar8.k(cVar);
            return true;
        }
        if (obj == a0.B) {
            e eVar9 = this.f3740w;
            if (eVar9 == null) {
                this.f3740w = new x(cVar, fValueOf);
                return true;
            }
            eVar9.k(cVar);
            return true;
        }
        if (obj == a0.o) {
            if (this.f3734q == null) {
                this.f3734q = new i(Collections.singletonList(new f0.a(fValueOf2)));
            }
            this.f3734q.k(cVar);
            return true;
        }
        if (obj == a0.p) {
            if (this.f3735r == null) {
                this.f3735r = new i(Collections.singletonList(new f0.a(fValueOf2)));
            }
            this.f3735r.k(cVar);
            return true;
        }
        if (obj == a0.l) {
            if (this.f3736s == null) {
                this.f3736s = new i(Collections.singletonList(new f0.a(fValueOf2)));
            }
            this.f3736s.k(cVar);
            return true;
        }
        if (obj == a0.m) {
            if (this.f3737t == null) {
                this.f3737t = new i(Collections.singletonList(new f0.a(fValueOf2)));
            }
            this.f3737t.k(cVar);
            return true;
        }
        if (obj != a0.n) {
            return false;
        }
        if (this.f3738u == null) {
            this.f3738u = new i(Collections.singletonList(new f0.a(fValueOf2)));
        }
        this.f3738u.k(cVar);
        return true;
    }

    public final void d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.e[i10] = 0.0f;
        }
    }

    public final Matrix e() {
        i iVar;
        i iVar2;
        PointF pointF;
        f0.d dVar;
        PointF pointF2;
        Matrix matrix = this.f3731a;
        matrix.reset();
        i iVar3 = this.f3736s;
        if ((iVar3 == null || iVar3.m() == 0.0f) && (((iVar = this.f3737t) == null || iVar.m() == 0.0f) && ((iVar2 = this.f3738u) == null || iVar2.m() == 0.0f))) {
            e eVar = this.m;
            if (eVar != null && (pointF2 = (PointF) eVar.f()) != null) {
                float f = pointF2.x;
                if (f != 0.0f || pointF2.y != 0.0f) {
                    matrix.preTranslate(f, pointF2.y);
                }
            }
            if (!this.f3741x) {
                e eVar2 = this.o;
                if (eVar2 != null) {
                    float fFloatValue = eVar2 instanceof x ? ((Float) eVar2.f()).floatValue() : ((i) eVar2).m();
                    if (fFloatValue != 0.0f) {
                        matrix.preRotate(fFloatValue);
                    }
                }
            } else if (eVar != null) {
                float f8 = eVar.d;
                PointF pointF3 = (PointF) eVar.f();
                float f10 = pointF3.x;
                float f11 = pointF3.y;
                eVar.j(1.0E-4f + f8);
                PointF pointF4 = (PointF) eVar.f();
                eVar.j(f8);
                matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f11, pointF4.x - f10)));
            }
            if (this.f3734q != null) {
                float fCos = this.f3735r == null ? 0.0f : (float) Math.cos(Math.toRadians((-r5.m()) + 90.0f));
                float fSin = this.f3735r == null ? 1.0f : (float) Math.sin(Math.toRadians((-r7.m()) + 90.0f));
                float fTan = (float) Math.tan(Math.toRadians(r1.m()));
                d();
                float[] fArr = this.e;
                fArr[0] = fCos;
                fArr[1] = fSin;
                float f12 = -fSin;
                fArr[3] = f12;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix2 = this.b;
                matrix2.setValues(fArr);
                d();
                fArr[0] = 1.0f;
                fArr[3] = fTan;
                fArr[4] = 1.0f;
                fArr[8] = 1.0f;
                Matrix matrix3 = this.c;
                matrix3.setValues(fArr);
                d();
                fArr[0] = fCos;
                fArr[1] = f12;
                fArr[3] = fSin;
                fArr[4] = fCos;
                fArr[8] = 1.0f;
                Matrix matrix4 = this.d;
                matrix4.setValues(fArr);
                matrix3.preConcat(matrix2);
                matrix4.preConcat(matrix3);
                matrix.preConcat(matrix4);
            }
            e eVar3 = this.n;
            if (eVar3 != null && (dVar = (f0.d) eVar3.f()) != null) {
                float f13 = dVar.f1980a;
                if (f13 != 1.0f || dVar.b != 1.0f) {
                    matrix.preScale(f13, dVar.b);
                }
            }
            e eVar4 = this.l;
            if (eVar4 != null && (pointF = (PointF) eVar4.f()) != null) {
                float f14 = pointF.x;
                if (f14 != 0.0f || pointF.y != 0.0f) {
                    matrix.preTranslate(-f14, -pointF.y);
                }
            }
        } else {
            i iVar4 = this.f3736s;
            float fM = iVar4 != null ? iVar4.m() : 0.0f;
            i iVar5 = this.f3737t;
            float fM2 = iVar5 != null ? iVar5.m() : 0.0f;
            i iVar6 = this.f3738u;
            float fM3 = iVar6 != null ? iVar6.m() : 0.0f;
            if (this.k || fM != this.f || fM2 != this.g || fM3 != this.h) {
                this.f = fM;
                this.g = fM2;
                this.h = fM3;
                if (fM != 0.0f) {
                    this.f3732i = (float) Math.cos(Math.toRadians(fM));
                } else {
                    this.f3732i = 1.0f;
                }
                if (fM2 != 0.0f) {
                    this.f3733j = (float) Math.cos(Math.toRadians(fM2));
                } else {
                    this.f3733j = 1.0f;
                }
                this.k = false;
            }
            e eVar5 = this.l;
            PointF pointF5 = eVar5 == null ? null : (PointF) eVar5.f();
            e eVar6 = this.m;
            PointF pointF6 = eVar6 == null ? null : (PointF) eVar6.f();
            e eVar7 = this.n;
            f0.d dVar2 = eVar7 != null ? (f0.d) eVar7.f() : null;
            float f15 = dVar2 != null ? dVar2.f1980a : 1.0f;
            float f16 = dVar2 != null ? dVar2.b : 1.0f;
            float f17 = this.f3732i;
            float f18 = this.f3733j;
            matrix.reset();
            if (pointF6 != null) {
                float f19 = pointF6.x;
                if (f19 != 0.0f || pointF6.y != 0.0f) {
                    matrix.preTranslate(f19, pointF6.y);
                }
            }
            if (fM3 != 0.0f) {
                matrix.preRotate(fM3);
            }
            if (fM2 != 0.0f) {
                matrix.preScale(f18, 1.0f);
            }
            if (fM != 0.0f) {
                matrix.preScale(1.0f, f17);
            }
            if (f15 != 1.0f || f16 != 1.0f) {
                matrix.preScale(f15, f16);
            }
            if (pointF5 != null) {
                float f20 = pointF5.x;
                if (f20 != 0.0f || pointF5.y != 0.0f) {
                    matrix.preTranslate(-f20, -pointF5.y);
                    return matrix;
                }
            }
        }
        return matrix;
    }

    public final Matrix f(float f) {
        e eVar = this.m;
        PointF pointF = eVar == null ? null : (PointF) eVar.f();
        e eVar2 = this.n;
        f0.d dVar = eVar2 == null ? null : (f0.d) eVar2.f();
        e eVar3 = this.l;
        PointF pointF2 = eVar3 != null ? (PointF) eVar3.f() : null;
        Matrix matrix = this.f3731a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        i iVar = this.f3736s;
        float fM = iVar != null ? iVar.m() * f : 0.0f;
        i iVar2 = this.f3737t;
        float fM2 = iVar2 != null ? iVar2.m() * f : 0.0f;
        i iVar3 = this.f3738u;
        float fM3 = iVar3 != null ? iVar3.m() * f : 0.0f;
        if (fM == 0.0f && fM2 == 0.0f && fM3 == 0.0f) {
            e eVar4 = this.o;
            if (eVar4 != null) {
                matrix.preRotate(((Float) eVar4.f()).floatValue() * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
        } else {
            float fCos = fM != 0.0f ? (float) Math.cos(Math.toRadians(fM)) : 1.0f;
            float fCos2 = fM2 != 0.0f ? (float) Math.cos(Math.toRadians(fM2)) : 1.0f;
            if (fM3 != 0.0f) {
                matrix.preRotate(fM3, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
            if (fM2 != 0.0f) {
                matrix.preScale(fCos2, 1.0f);
            }
            if (fM != 0.0f) {
                matrix.preScale(1.0f, fCos);
            }
        }
        if (dVar != null) {
            double d = f;
            matrix.preScale((float) Math.pow(dVar.f1980a, d), (float) Math.pow(dVar.b, d));
        }
        return matrix;
    }
}
