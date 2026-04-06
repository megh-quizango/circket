package a0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import r.w;
import u.t;
import u.u;
import u.x;
import y.m;
import z.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends a {
    public final StringBuilder D;
    public final StringBuilder E;
    public final StringBuilder F;
    public final StringBuilder G;
    public final RectF H;
    public final Matrix I;
    public final j J;
    public final j K;
    public final HashMap L;
    public final LongSparseArray M;
    public final ArrayList N;
    public final ArrayList O;
    public final u P;
    public final w Q;
    public final r.i R;
    public final a0 S;
    public final u.f T;
    public x U;
    public final u.f V;
    public x W;
    public final u.i X;
    public x Y;
    public final u.i Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public x f89a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final u.k f90b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public x f91c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public x f92d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final u.k f93e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final u.k f94f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final u.k f95g0;

    public l(w wVar, f fVar) {
        y.l lVar;
        y.l lVar2;
        y.d dVar;
        y.l lVar3;
        y.d dVar2;
        y.l lVar4;
        y.d dVar3;
        m mVar;
        y.d dVar4;
        m mVar2;
        y.b bVar;
        m mVar3;
        y.b bVar2;
        m mVar4;
        y.a aVar;
        m mVar5;
        y.a aVar2;
        super(wVar, fVar);
        this.D = new StringBuilder(2);
        this.E = new StringBuilder(0);
        this.F = new StringBuilder(0);
        this.G = new StringBuilder(0);
        this.H = new RectF();
        this.I = new Matrix();
        j jVar = new j(1);
        jVar.setStyle(Paint.Style.FILL);
        this.J = jVar;
        j jVar2 = new j(1);
        jVar2.setStyle(Paint.Style.STROKE);
        this.K = jVar2;
        this.L = new HashMap();
        this.M = new LongSparseArray();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.S = a0.k;
        this.Q = wVar;
        this.R = fVar.b;
        u uVar = new u((List) fVar.f79q.b);
        this.P = uVar;
        uVar.a(this);
        g(uVar);
        y.k kVar = fVar.f80r;
        if (kVar != null && (mVar5 = kVar.f4000a) != null && (aVar2 = mVar5.f4002a) != null) {
            u.e eVarA = aVar2.a();
            this.T = (u.f) eVarA;
            eVarA.a(this);
            g(eVarA);
        }
        if (kVar != null && (mVar4 = kVar.f4000a) != null && (aVar = mVar4.b) != null) {
            u.e eVarA2 = aVar.a();
            this.V = (u.f) eVarA2;
            eVarA2.a(this);
            g(eVarA2);
        }
        if (kVar != null && (mVar3 = kVar.f4000a) != null && (bVar2 = mVar3.c) != null) {
            u.i iVarA = bVar2.a();
            this.X = iVarA;
            iVarA.a(this);
            g(iVarA);
        }
        if (kVar != null && (mVar2 = kVar.f4000a) != null && (bVar = mVar2.d) != null) {
            u.i iVarA2 = bVar.a();
            this.Z = iVarA2;
            iVarA2.a(this);
            g(iVarA2);
        }
        if (kVar != null && (mVar = kVar.f4000a) != null && (dVar4 = mVar.e) != null) {
            u.e eVarA3 = dVar4.a();
            this.f90b0 = (u.k) eVarA3;
            eVarA3.a(this);
            g(eVarA3);
        }
        if (kVar != null && (lVar4 = kVar.b) != null && (dVar3 = lVar4.f4001a) != null) {
            u.e eVarA4 = dVar3.a();
            this.f93e0 = (u.k) eVarA4;
            eVarA4.a(this);
            g(eVarA4);
        }
        if (kVar != null && (lVar3 = kVar.b) != null && (dVar2 = lVar3.b) != null) {
            u.e eVarA5 = dVar2.a();
            this.f94f0 = (u.k) eVarA5;
            eVarA5.a(this);
            g(eVarA5);
        }
        if (kVar != null && (lVar2 = kVar.b) != null && (dVar = lVar2.c) != null) {
            u.e eVarA6 = dVar.a();
            this.f95g0 = (u.k) eVarA6;
            eVarA6.a(this);
            g(eVarA6);
        }
        if (kVar == null || (lVar = kVar.b) == null) {
            return;
        }
        this.S = lVar.d;
    }

    public static void t(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void u(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // a0.a, x.g
    public final void e(f0.c cVar, Object obj) {
        super.e(cVar, obj);
        PointF pointF = r.a0.f2985a;
        if (obj == 1) {
            x xVar = this.U;
            if (xVar != null) {
                n(xVar);
            }
            x xVar2 = new x(cVar);
            this.U = xVar2;
            xVar2.a(this);
            g(this.U);
            return;
        }
        if (obj == 2) {
            x xVar3 = this.W;
            if (xVar3 != null) {
                n(xVar3);
            }
            x xVar4 = new x(cVar);
            this.W = xVar4;
            xVar4.a(this);
            g(this.W);
            return;
        }
        if (obj == r.a0.f2988q) {
            x xVar5 = this.Y;
            if (xVar5 != null) {
                n(xVar5);
            }
            x xVar6 = new x(cVar);
            this.Y = xVar6;
            xVar6.a(this);
            g(this.Y);
            return;
        }
        if (obj == r.a0.f2989r) {
            x xVar7 = this.f89a0;
            if (xVar7 != null) {
                n(xVar7);
            }
            x xVar8 = new x(cVar);
            this.f89a0 = xVar8;
            xVar8.a(this);
            g(this.f89a0);
            return;
        }
        if (obj == r.a0.D) {
            x xVar9 = this.f91c0;
            if (xVar9 != null) {
                n(xVar9);
            }
            x xVar10 = new x(cVar);
            this.f91c0 = xVar10;
            xVar10.a(this);
            g(this.f91c0);
            return;
        }
        if (obj != r.a0.K) {
            if (obj == r.a0.M) {
                u uVar = this.P;
                uVar.getClass();
                uVar.k(new t(new f0.b(), cVar, new x.c()));
                return;
            }
            return;
        }
        x xVar11 = this.f92d0;
        if (xVar11 != null) {
            n(xVar11);
        }
        x xVar12 = new x(cVar);
        this.f92d0 = xVar12;
        xVar12.a(this);
        g(this.f92d0);
    }

    @Override // a0.a, t.f
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        super.f(rectF, matrix, z10);
        r.i iVar = this.R;
        rectF.set(0.0f, 0.0f, iVar.k.width(), iVar.k.height());
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0541, code lost:
    
        r3.insert(0, r6);
        r5 = r5 + 1;
        r1 = r23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02ea  */
    @Override // a0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(android.graphics.Canvas r31, android.graphics.Matrix r32, int r33, e0.b r34) {
        /*
            Method dump skipped, instruction units count: 1486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.l.j(android.graphics.Canvas, android.graphics.Matrix, int, e0.b):void");
    }

    public final String r(int i10, String str) {
        int iCodePointAt = str.codePointAt(i10);
        int iCharCount = Character.charCount(iCodePointAt) + i10;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (Character.getType(iCodePointAt2) != 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j10 = iCodePointAt;
        LongSparseArray longSparseArray = this.M;
        if (longSparseArray.containsKey(j10)) {
            return (String) longSparseArray.get(j10);
        }
        StringBuilder sb = this.D;
        sb.setLength(0);
        while (i10 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i10);
            sb.appendCodePoint(iCodePointAt3);
            i10 += Character.charCount(iCodePointAt3);
        }
        String string = sb.toString();
        longSparseArray.put(j10, string);
        return string;
    }

    public final void s(x.c cVar, int i10, int i11) {
        x xVar = this.U;
        j jVar = this.J;
        if (xVar != null) {
            jVar.setColor(((Integer) xVar.f()).intValue());
        } else {
            u.f fVar = this.T;
            if (fVar == null || !w(i11)) {
                jVar.setColor(cVar.h);
            } else {
                jVar.setColor(((Integer) fVar.f()).intValue());
            }
        }
        x xVar2 = this.W;
        j jVar2 = this.K;
        if (xVar2 != null) {
            jVar2.setColor(((Integer) xVar2.f()).intValue());
        } else {
            u.f fVar2 = this.V;
            if (fVar2 == null || !w(i11)) {
                jVar2.setColor(cVar.f3965i);
            } else {
                jVar2.setColor(((Integer) fVar2.f()).intValue());
            }
        }
        u.e eVar = this.f70w.p;
        int iIntValue = 100;
        int iIntValue2 = eVar == null ? 100 : ((Integer) eVar.f()).intValue();
        u.k kVar = this.f90b0;
        if (kVar != null && w(i11)) {
            iIntValue = ((Integer) kVar.f()).intValue();
        }
        int iRound = Math.round((((iIntValue / 100.0f) * ((iIntValue2 * 255.0f) / 100.0f)) * i10) / 255.0f);
        jVar.setAlpha(iRound);
        jVar2.setAlpha(iRound);
        x xVar3 = this.Y;
        if (xVar3 != null) {
            jVar2.setStrokeWidth(((Float) xVar3.f()).floatValue());
            return;
        }
        u.i iVar = this.X;
        if (iVar == null || !w(i11)) {
            jVar2.setStrokeWidth(e0.l.c() * cVar.f3966j);
        } else {
            jVar2.setStrokeWidth(((Float) iVar.f()).floatValue());
        }
    }

    public final k v(int i10) {
        ArrayList arrayList = this.O;
        for (int size = arrayList.size(); size < i10; size++) {
            k kVar = new k();
            kVar.f88a = "";
            kVar.b = 0.0f;
            arrayList.add(kVar);
        }
        return (k) arrayList.get(i10 - 1);
    }

    public final boolean w(int i10) {
        u.k kVar;
        int length = ((x.c) this.P.f()).f3964a.length();
        u.k kVar2 = this.f93e0;
        if (kVar2 == null || (kVar = this.f94f0) == null) {
            return true;
        }
        int iMin = Math.min(((Integer) kVar2.f()).intValue(), ((Integer) kVar.f()).intValue());
        int iMax = Math.max(((Integer) kVar2.f()).intValue(), ((Integer) kVar.f()).intValue());
        u.k kVar3 = this.f95g0;
        if (kVar3 != null) {
            int iIntValue = ((Integer) kVar3.f()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.S == a0.k) {
            return i10 >= iMin && i10 < iMax;
        }
        float f = (i10 / length) * 100.0f;
        return f >= ((float) iMin) && f < ((float) iMax);
    }

    public final boolean x(Canvas canvas, x.c cVar, int i10, float f) {
        PointF pointF = cVar.l;
        PointF pointF2 = cVar.m;
        float fC = e0.l.c();
        float f8 = (i10 * cVar.f * fC) + (pointF == null ? 0.0f : (cVar.f * fC) + pointF.y);
        if (this.Q.F && pointF2 != null && pointF != null && f8 >= pointF.y + pointF2.y + cVar.c) {
            return false;
        }
        float f10 = pointF == null ? 0.0f : pointF.x;
        float f11 = pointF2 != null ? pointF2.x : 0.0f;
        int iOrdinal = cVar.d.ordinal();
        if (iOrdinal == 0) {
            canvas.translate(f10, f8);
            return true;
        }
        if (iOrdinal == 1) {
            canvas.translate((f10 + f11) - f, f8);
            return true;
        }
        if (iOrdinal != 2) {
            return true;
        }
        canvas.translate(((f11 / 2.0f) + f10) - (f / 2.0f), f8);
        return true;
    }

    public final List y(String str, float f, x.d dVar, float f8, float f10, boolean z10) {
        float fMeasureText;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char cCharAt = str.charAt(i13);
            if (z10) {
                x.e eVar = (x.e) this.R.h.get(x.e.a(cCharAt, dVar.f3967a, dVar.c));
                if (eVar != null) {
                    fMeasureText = (e0.l.c() * ((float) eVar.c) * f8) + f10;
                }
            } else {
                fMeasureText = this.J.measureText(str.substring(i13, i13 + 1)) + f10;
            }
            if (cCharAt == ' ') {
                z11 = true;
                f13 = fMeasureText;
            } else if (z11) {
                z11 = false;
                i12 = i13;
                f12 = fMeasureText;
            } else {
                f12 += fMeasureText;
            }
            f11 += fMeasureText;
            if (f > 0.0f && f11 >= f && cCharAt != ' ') {
                i10++;
                k kVarV = v(i10);
                if (i12 == i11) {
                    kVarV.f88a = str.substring(i11, i13).trim();
                    kVarV.b = (f11 - fMeasureText) - ((r10.length() - r8.length()) * f13);
                    i11 = i13;
                    i12 = i11;
                    f11 = fMeasureText;
                    f12 = f11;
                } else {
                    kVarV.f88a = str.substring(i11, i12 - 1).trim();
                    kVarV.b = ((f11 - f12) - ((r8.length() - r14.length()) * f13)) - f13;
                    f11 = f12;
                    i11 = i12;
                }
            }
        }
        if (f11 > 0.0f) {
            i10++;
            k kVarV2 = v(i10);
            kVarV2.f88a = str.substring(i11);
            kVarV2.b = f11;
        }
        return this.O.subList(0, i10);
    }
}
