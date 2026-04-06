package t;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.List;
import r.a0;
import r.w;
import z.y;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class o implements n, u.a, l {
    public final String e;
    public final w f;
    public final z.m g;
    public final boolean h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u.i f3623j;
    public final u.e k;
    public final u.i l;
    public final u.i m;
    public final u.i n;
    public final u.i o;
    public final u.i p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3625r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3621a = new Path();
    public final Path b = new Path();
    public final PathMeasure c = new PathMeasure();
    public final float[] d = new float[2];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f3624q = new c();

    public o(w wVar, a0.a aVar, z.n nVar) {
        this.f = wVar;
        this.e = nVar.f4048a;
        z.m mVar = nVar.b;
        this.g = mVar;
        this.h = nVar.f4050j;
        this.f3622i = nVar.k;
        u.i iVarA = nVar.c.a();
        this.f3623j = iVarA;
        u.e eVarA = nVar.d.a();
        this.k = eVarA;
        u.i iVarA2 = nVar.e.a();
        this.l = iVarA2;
        u.i iVarA3 = nVar.g.a();
        this.n = iVarA3;
        u.i iVarA4 = nVar.f4049i.a();
        this.p = iVarA4;
        z.m mVar2 = z.m.STAR;
        if (mVar == mVar2) {
            this.m = nVar.f.a();
            this.o = nVar.h.a();
        } else {
            this.m = null;
            this.o = null;
        }
        aVar.g(iVarA);
        aVar.g(eVarA);
        aVar.g(iVarA2);
        aVar.g(iVarA3);
        aVar.g(iVarA4);
        if (mVar == mVar2) {
            aVar.g(this.m);
            aVar.g(this.o);
        }
        iVarA.a(this);
        eVarA.a(this);
        iVarA2.a(this);
        iVarA3.a(this);
        iVarA4.a(this);
        if (mVar == mVar2) {
            this.m.a(this);
            this.o.a(this);
        }
    }

    @Override // u.a
    public final void a() {
        this.f3625r = false;
        this.f.invalidateSelf();
    }

    @Override // t.d
    public final void b(List list, List list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 >= arrayList.size()) {
                return;
            }
            d dVar = (d) arrayList.get(i10);
            if (dVar instanceof u) {
                u uVar = (u) dVar;
                if (uVar.c == y.f4063j) {
                    this.f3624q.f3595a.add(uVar);
                    uVar.d(this);
                }
            }
            i10++;
        }
    }

    @Override // x.g
    public final void d(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        e0.i.g(fVar, i10, arrayList, fVar2, this);
    }

    @Override // x.g
    public final void e(f0.c cVar, Object obj) {
        u.i iVar;
        u.i iVar2;
        if (obj == a0.f2992u) {
            this.f3623j.k(cVar);
            return;
        }
        if (obj == a0.f2993v) {
            this.l.k(cVar);
            return;
        }
        if (obj == a0.f2986i) {
            this.k.k(cVar);
            return;
        }
        if (obj == a0.f2994w && (iVar2 = this.m) != null) {
            iVar2.k(cVar);
            return;
        }
        if (obj == a0.f2995x) {
            this.n.k(cVar);
            return;
        }
        if (obj == a0.f2996y && (iVar = this.o) != null) {
            iVar.k(cVar);
        } else if (obj == a0.f2997z) {
            this.p.k(cVar);
        }
    }

    @Override // t.d
    public final String getName() {
        return this.e;
    }

    @Override // t.n
    public final Path getPath() {
        boolean z10;
        float f;
        double d;
        float f8;
        float f10;
        float f11;
        float f12;
        float f13;
        int i10;
        double d10;
        boolean z11 = this.f3625r;
        Path path = this.f3621a;
        if (z11) {
            return path;
        }
        path.reset();
        if (this.h) {
            this.f3625r = true;
            return path;
        }
        int iOrdinal = this.g.ordinal();
        u.e eVar = this.k;
        u.i iVar = this.n;
        u.i iVar2 = this.p;
        double dFloatValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        u.i iVar3 = this.l;
        u.i iVar4 = this.f3623j;
        if (iOrdinal == 0) {
            z10 = true;
            float fFloatValue = ((Float) iVar4.f()).floatValue();
            if (iVar3 != null) {
                dFloatValue = ((Float) iVar3.f()).floatValue();
            }
            double radians = Math.toRadians(dFloatValue - 90.0d);
            double d11 = fFloatValue;
            float f14 = (float) (6.283185307179586d / d11);
            if (this.f3622i) {
                f14 *= -1.0f;
            }
            float f15 = f14;
            float f16 = f15 / 2.0f;
            float f17 = fFloatValue - ((int) fFloatValue);
            if (f17 != 0.0f) {
                f = 2.0f;
                radians += (double) ((1.0f - f17) * f16);
            } else {
                f = 2.0f;
            }
            float fFloatValue2 = ((Float) iVar.f()).floatValue();
            float fFloatValue3 = ((Float) this.m.f()).floatValue();
            u.i iVar5 = this.o;
            float fFloatValue4 = iVar5 != null ? ((Float) iVar5.f()).floatValue() / 100.0f : 0.0f;
            float fFloatValue5 = iVar2 != null ? ((Float) iVar2.f()).floatValue() / 100.0f : 0.0f;
            if (f17 != 0.0f) {
                float fA = a5.a.a(fFloatValue2, fFloatValue3, f17, fFloatValue3);
                double d12 = fA;
                f11 = fA;
                float fCos = (float) (Math.cos(radians) * d12);
                float fSin = (float) (Math.sin(radians) * d12);
                path.moveTo(fCos, fSin);
                d = radians + ((double) ((f15 * f17) / f));
                f8 = fCos;
                f10 = fSin;
            } else {
                double d13 = fFloatValue2;
                float fCos2 = (float) (Math.cos(radians) * d13);
                float fSin2 = (float) (Math.sin(radians) * d13);
                path.moveTo(fCos2, fSin2);
                d = radians + ((double) f16);
                f8 = fCos2;
                f10 = fSin2;
                f11 = 0.0f;
            }
            double dCeil = Math.ceil(d11) * 2.0d;
            double d14 = d;
            int i11 = 0;
            boolean z12 = false;
            while (true) {
                double d15 = i11;
                if (d15 >= dCeil) {
                    break;
                }
                float f18 = z12 ? fFloatValue2 : fFloatValue3;
                float f19 = (f11 == 0.0f || d15 != dCeil - 2.0d) ? f16 : (f15 * f17) / f;
                if (f11 != 0.0f && d15 == dCeil - 1.0d) {
                    f18 = f11;
                }
                double d16 = f18;
                float fCos3 = (float) (Math.cos(d14) * d16);
                float fSin3 = (float) (Math.sin(d14) * d16);
                if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                    path.lineTo(fCos3, fSin3);
                    f12 = f17;
                    f13 = fCos3;
                } else {
                    f12 = f17;
                    Path path2 = path;
                    double dAtan2 = (float) (Math.atan2(f10, f8) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    float f20 = f8;
                    float f21 = f10;
                    double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan22);
                    float fSin5 = (float) Math.sin(dAtan22);
                    float f22 = z12 ? fFloatValue4 : fFloatValue5;
                    float f23 = z12 ? fFloatValue5 : fFloatValue4;
                    float f24 = (z12 ? fFloatValue3 : fFloatValue2) * f22 * 0.47829f;
                    float f25 = fCos4 * f24;
                    float f26 = f24 * fSin4;
                    float f27 = (z12 ? fFloatValue2 : fFloatValue3) * f23 * 0.47829f;
                    float f28 = fCos5 * f27;
                    float f29 = f27 * fSin5;
                    if (f17 != 0.0f) {
                        if (i11 == 0) {
                            f25 *= f12;
                            f26 *= f12;
                        } else if (d15 == dCeil - 1.0d) {
                            f28 *= f12;
                            f29 *= f12;
                        }
                    }
                    f13 = fCos3;
                    path = path2;
                    path.cubicTo(f20 - f25, f21 - f26, f28 + fCos3, fSin3 + f29, f13, fSin3);
                }
                d14 += (double) f19;
                z12 = !z12;
                i11++;
                f8 = f13;
                f10 = fSin3;
                f17 = f12;
                f = 2.0f;
            }
            PointF pointF = (PointF) eVar.f();
            path.offset(pointF.x, pointF.y);
            path.close();
        } else if (iOrdinal != 1) {
            z10 = true;
        } else {
            int iFloor = (int) Math.floor(((Float) iVar4.f()).floatValue());
            if (iVar3 != null) {
                dFloatValue = ((Float) iVar3.f()).floatValue();
            }
            double radians2 = Math.toRadians(dFloatValue - 90.0d);
            double d17 = iFloor;
            float fFloatValue6 = ((Float) iVar2.f()).floatValue() / 100.0f;
            float fFloatValue7 = ((Float) iVar.f()).floatValue();
            double d18 = fFloatValue7;
            z10 = true;
            float fCos6 = (float) (Math.cos(radians2) * d18);
            float fSin6 = (float) (Math.sin(radians2) * d18);
            path.moveTo(fCos6, fSin6);
            double d19 = (float) (6.283185307179586d / d17);
            double dCeil2 = Math.ceil(d17);
            double d20 = radians2 + d19;
            int i12 = 0;
            while (true) {
                double d21 = i12;
                if (d21 >= dCeil2) {
                    break;
                }
                double d22 = dCeil2;
                float fCos7 = (float) (Math.cos(d20) * d18);
                float fSin7 = (float) (Math.sin(d20) * d18);
                if (fFloatValue6 != 0.0f) {
                    i10 = i12;
                    Path path3 = path;
                    d10 = d18;
                    double dAtan23 = (float) (Math.atan2(fSin6, fCos6) - 1.5707963267948966d);
                    float fCos8 = (float) Math.cos(dAtan23);
                    float fSin8 = (float) Math.sin(dAtan23);
                    double dAtan24 = (float) (Math.atan2(fSin7, fCos7) - 1.5707963267948966d);
                    float f30 = fFloatValue7 * fFloatValue6 * 0.25f;
                    float f31 = f30 * fCos8;
                    float f32 = f30 * fSin8;
                    float fCos9 = ((float) Math.cos(dAtan24)) * f30;
                    float fSin9 = f30 * ((float) Math.sin(dAtan24));
                    if (d21 == d22 - 1.0d) {
                        Path path4 = this.b;
                        path4.reset();
                        path4.moveTo(fCos6, fSin6);
                        float f33 = fCos6 - f31;
                        float f34 = fSin6 - f32;
                        float f35 = fCos7 + fCos9;
                        float f36 = fSin7 + fSin9;
                        path4.cubicTo(f33, f34, f35, f36, fCos7, fSin7);
                        PathMeasure pathMeasure = this.c;
                        pathMeasure.setPath(path4, false);
                        float length = pathMeasure.getLength() * 0.9999f;
                        float[] fArr = this.d;
                        pathMeasure.getPosTan(length, fArr, null);
                        path = path3;
                        path.cubicTo(f33, f34, f35, f36, fArr[0], fArr[1]);
                        fCos6 = fCos7;
                        fSin6 = fSin7;
                    } else {
                        float f37 = fSin7 + fSin9;
                        path = path3;
                        fSin6 = fSin7;
                        path.cubicTo(fCos6 - f31, fSin6 - f32, fCos7 + fCos9, f37, fCos7, fSin6);
                        fCos6 = fCos7;
                    }
                } else {
                    i10 = i12;
                    d10 = d18;
                    fCos6 = fCos7;
                    fSin6 = fSin7;
                    if (d21 == d22 - 1.0d) {
                        i12 = i10 + 1;
                        dCeil2 = d22;
                        d18 = d10;
                    } else {
                        path.lineTo(fCos6, fSin6);
                    }
                }
                d20 += d19;
                i12 = i10 + 1;
                dCeil2 = d22;
                d18 = d10;
            }
            PointF pointF2 = (PointF) eVar.f();
            path.offset(pointF2.x, pointF2.y);
            path.close();
        }
        path.close();
        this.f3624q.a(path);
        this.f3625r = z10;
        return path;
    }
}
