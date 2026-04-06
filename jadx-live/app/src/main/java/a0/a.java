package a0;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import r.e0;
import r.w;
import u.m;
import u.v;
import y.n;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements t.f, u.a, x.g {
    public float A;
    public BlurMaskFilter B;
    public s.a C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f61a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final s.a d = new s.a(1);
    public final s.a e;
    public final s.a f;
    public final s.a g;
    public final s.a h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f62i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f63j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final Matrix n;
    public final w o;
    public final f p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final m f64q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u.i f65r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f66s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a f67t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f68u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f69v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final u.w f70w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f71x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f72y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public s.a f73z;

    public a(w wVar, f fVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new s.a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new s.a(1, mode2);
        s.a aVar = new s.a(1);
        this.g = aVar;
        this.h = new s.a(PorterDuff.Mode.CLEAR);
        this.f62i = new RectF();
        this.f63j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Matrix();
        this.f69v = new ArrayList();
        this.f71x = true;
        this.A = 0.0f;
        this.o = wVar;
        this.p = fVar;
        String str = fVar.c;
        List list = fVar.h;
        if (fVar.f83u == e.k) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        n nVar = fVar.f77i;
        nVar.getClass();
        u.w wVar2 = new u.w(nVar);
        this.f70w = wVar2;
        wVar2.b(this);
        if (list != null && !list.isEmpty()) {
            m mVar = new m(list);
            this.f64q = mVar;
            ArrayList arrayList = mVar.f3719a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((u.e) obj).a(this);
            }
            ArrayList arrayList2 = this.f64q.b;
            int size2 = arrayList2.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                u.e eVar = (u.e) obj2;
                g(eVar);
                eVar.a(this);
            }
        }
        f fVar2 = this.p;
        if (fVar2.f82t.isEmpty()) {
            if (true != this.f71x) {
                this.f71x = true;
                this.o.invalidateSelf();
                return;
            }
            return;
        }
        u.i iVar = new u.i(fVar2.f82t);
        this.f65r = iVar;
        iVar.b = true;
        iVar.a(new v(this, 3));
        boolean z10 = ((Float) this.f65r.f()).floatValue() == 1.0f;
        if (z10 != this.f71x) {
            this.f71x = z10;
            this.o.invalidateSelf();
        }
        g(this.f65r);
    }

    @Override // u.a
    public final void a() {
        this.o.invalidateSelf();
    }

    @Override // t.d
    public final void b(List list, List list2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0133  */
    @Override // t.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(android.graphics.Canvas r25, android.graphics.Matrix r26, int r27, e0.b r28) {
        /*
            Method dump skipped, instruction units count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.a.c(android.graphics.Canvas, android.graphics.Matrix, int, e0.b):void");
    }

    @Override // x.g
    public final void d(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        a aVar = this.f66s;
        f fVar3 = this.p;
        if (aVar != null) {
            String str = aVar.p.c;
            x.f fVar4 = new x.f(fVar2);
            fVar4.f3969a.add(str);
            if (fVar.a(i10, this.f66s.p.c)) {
                a aVar2 = this.f66s;
                x.f fVar5 = new x.f(fVar4);
                fVar5.b = aVar2;
                arrayList.add(fVar5);
            }
            if (fVar.c(i10, this.f66s.p.c) && fVar.d(i10, fVar3.c)) {
                this.f66s.o(fVar, fVar.b(i10, this.f66s.p.c) + i10, arrayList, fVar4);
            }
        }
        String str2 = fVar3.c;
        String str3 = fVar3.c;
        if (fVar.c(i10, str2)) {
            if (!"__container".equals(str3)) {
                x.f fVar6 = new x.f(fVar2);
                fVar6.f3969a.add(str3);
                if (fVar.a(i10, str3)) {
                    x.f fVar7 = new x.f(fVar6);
                    fVar7.b = this;
                    arrayList.add(fVar7);
                }
                fVar2 = fVar6;
            }
            if (fVar.d(i10, str3)) {
                o(fVar, fVar.b(i10, str3) + i10, arrayList, fVar2);
            }
        }
    }

    @Override // x.g
    public void e(f0.c cVar, Object obj) {
        this.f70w.c(cVar, obj);
    }

    @Override // t.f
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        this.f62i.set(0.0f, 0.0f, 0.0f, 0.0f);
        h();
        Matrix matrix2 = this.n;
        matrix2.set(matrix);
        if (z10) {
            List list = this.f68u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((a) this.f68u.get(size)).f70w.e());
                }
            } else {
                a aVar = this.f67t;
                if (aVar != null) {
                    matrix2.preConcat(aVar.f70w.e());
                }
            }
        }
        matrix2.preConcat(this.f70w.e());
    }

    public final void g(u.e eVar) {
        if (eVar == null) {
            return;
        }
        this.f69v.add(eVar);
    }

    public final void h() {
        if (this.f68u != null) {
            return;
        }
        if (this.f67t == null) {
            this.f68u = Collections.EMPTY_LIST;
            return;
        }
        this.f68u = new ArrayList();
        for (a aVar = this.f67t; aVar != null; aVar = aVar.f67t) {
            this.f68u.add(aVar);
        }
    }

    public final void i(Canvas canvas) {
        b0.g gVar = r.d.f3000a;
        RectF rectF = this.f62i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
    }

    public abstract void j(Canvas canvas, Matrix matrix, int i10, e0.b bVar);

    public z.a k() {
        return this.p.f85w;
    }

    public final boolean l() {
        m mVar = this.f64q;
        return (mVar == null || mVar.f3719a.isEmpty()) ? false : true;
    }

    public final void m() {
        e0 e0Var = this.o.f3028j.f3008a;
        String str = this.p.c;
        HashMap map = e0Var.c;
        if (e0Var.f3002a) {
            e0.h hVar = (e0.h) map.get(str);
            if (hVar == null) {
                hVar = new e0.h();
                map.put(str, hVar);
            }
            int i10 = hVar.f1864a + 1;
            hVar.f1864a = i10;
            if (i10 == Integer.MAX_VALUE) {
                hVar.f1864a = i10 / 2;
            }
            if (str.equals("__container")) {
                Iterator<E> it = e0Var.b.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    public final void n(u.e eVar) {
        this.f69v.remove(eVar);
    }

    public void o(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
    }

    public void p(boolean z10) {
        if (z10 && this.f73z == null) {
            this.f73z = new s.a();
        }
        this.f72y = z10;
    }

    public void q(float f) {
        ArrayList arrayList = this.f69v;
        m mVar = this.f64q;
        b0.g gVar = r.d.f3000a;
        u.w wVar = this.f70w;
        u.e eVar = wVar.p;
        if (eVar != null) {
            eVar.j(f);
        }
        u.e eVar2 = wVar.f3739v;
        if (eVar2 != null) {
            eVar2.j(f);
        }
        u.e eVar3 = wVar.f3740w;
        if (eVar3 != null) {
            eVar3.j(f);
        }
        u.e eVar4 = wVar.l;
        if (eVar4 != null) {
            eVar4.j(f);
        }
        u.e eVar5 = wVar.m;
        if (eVar5 != null) {
            eVar5.j(f);
        }
        u.e eVar6 = wVar.n;
        if (eVar6 != null) {
            eVar6.j(f);
        }
        u.e eVar7 = wVar.o;
        if (eVar7 != null) {
            eVar7.j(f);
        }
        u.i iVar = wVar.f3734q;
        if (iVar != null) {
            iVar.j(f);
        }
        u.i iVar2 = wVar.f3735r;
        if (iVar2 != null) {
            iVar2.j(f);
        }
        u.i iVar3 = wVar.f3736s;
        if (iVar3 != null) {
            iVar3.j(f);
        }
        u.i iVar4 = wVar.f3737t;
        if (iVar4 != null) {
            iVar4.j(f);
        }
        u.i iVar5 = wVar.f3738u;
        if (iVar5 != null) {
            iVar5.j(f);
        }
        if (mVar != null) {
            ArrayList arrayList2 = mVar.f3719a;
            for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                ((u.e) arrayList2.get(i10)).j(f);
            }
            b0.g gVar2 = r.d.f3000a;
        }
        u.i iVar6 = this.f65r;
        if (iVar6 != null) {
            iVar6.j(f);
        }
        a aVar = this.f66s;
        if (aVar != null) {
            aVar.q(f);
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((u.e) arrayList.get(i11)).j(f);
        }
        b0.g gVar3 = r.d.f3000a;
    }
}
