package a0;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import e0.j;
import java.util.ArrayList;
import java.util.List;
import r.a0;
import r.w;
import u.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class b extends a {
    public u.e D;
    public final ArrayList E;
    public final RectF F;
    public final RectF G;
    public final RectF H;
    public final e0.j I;
    public final j.a J;
    public float K;
    public boolean L;
    public final u.h M;

    public b(w wVar, f fVar, List<f> list, r.i iVar) {
        int i10;
        a aVar;
        a bVar;
        super(wVar, fVar);
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new e0.j();
        this.J = new j.a();
        this.L = true;
        y.b bVar2 = fVar.f81s;
        if (bVar2 != null) {
            u.i iVarA = bVar2.a();
            this.D = iVarA;
            g(iVarA);
            this.D.a(this);
        } else {
            this.D = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(iVar.f3010j.size());
        int size = list.size() - 1;
        a aVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            f fVar2 = list.get(size);
            int iOrdinal = fVar2.e.ordinal();
            if (iOrdinal == 0) {
                bVar = new b(wVar, fVar2, (List) iVar.c.get(fVar2.g), iVar);
            } else if (iOrdinal == 1) {
                bVar = new i(wVar, fVar2);
            } else if (iOrdinal == 2) {
                bVar = new c(wVar, fVar2);
            } else if (iOrdinal == 3) {
                bVar = new g(wVar, fVar2);
            } else if (iOrdinal == 4) {
                bVar = new h(wVar, fVar2, this, iVar);
            } else if (iOrdinal != 5) {
                e0.e.b("Unknown layer type " + fVar2.e);
                bVar = null;
            } else {
                bVar = new l(wVar, fVar2);
            }
            if (bVar != null) {
                longSparseArray.put(bVar.p.d, bVar);
                if (aVar2 != null) {
                    aVar2.f66s = bVar;
                    aVar2 = null;
                } else {
                    this.E.add(0, bVar);
                    int iOrdinal2 = fVar2.f83u.ordinal();
                    if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                        aVar2 = bVar;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < longSparseArray.size(); i10++) {
            a aVar3 = (a) longSparseArray.get(longSparseArray.keyAt(i10));
            if (aVar3 != null && (aVar = (a) longSparseArray.get(aVar3.p.f)) != null) {
                aVar3.f67t = aVar;
            }
        }
        c0.i iVar2 = this.p.f86x;
        if (iVar2 != null) {
            this.M = new u.h(this, this, iVar2);
        }
    }

    @Override // a0.a, x.g
    public final void e(f0.c cVar, Object obj) {
        super.e(cVar, obj);
        if (obj == a0.C) {
            x xVar = new x(cVar);
            this.D = xVar;
            xVar.a(this);
            g(this.D);
            return;
        }
        u.h hVar = this.M;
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
        super.f(rectF, matrix, z10);
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.F;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((a) arrayList.get(size)).f(rectF2, this.n, true);
            rectF.union(rectF2);
        }
    }

    @Override // a0.a
    public final void j(Canvas canvas, Matrix matrix, int i10, e0.b bVar) {
        Canvas canvasE;
        e0.j jVar = this.I;
        RectF rectF = this.H;
        f fVar = this.p;
        w wVar = this.o;
        u.h hVar = this.M;
        j.a aVar = this.J;
        ArrayList arrayList = this.E;
        RectF rectF2 = this.G;
        b0.g gVar = r.d.f3000a;
        boolean z10 = (wVar.D && arrayList.size() > 1 && i10 != 255) || ((bVar != null || hVar != null) && wVar.E);
        int i11 = z10 ? 255 : i10;
        e0.b bVarB = hVar != null ? hVar.b(matrix, i11) : bVar;
        if (this.L || !"__container".equals(fVar.c)) {
            rectF2.set(0.0f, 0.0f, fVar.o, fVar.p);
            matrix.mapRect(rectF2);
        } else {
            rectF2.setEmpty();
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                ((a) obj).f(rectF, matrix, true);
                rectF2.union(rectF);
            }
        }
        if (z10) {
            aVar.b = null;
            aVar.f1879a = i10;
            if (bVarB != null) {
                if (Color.alpha(bVarB.d) > 0) {
                    aVar.b = bVarB;
                } else {
                    aVar.b = null;
                }
                bVarB = null;
            }
            canvasE = jVar.e(canvas, rectF2, aVar);
        } else {
            canvasE = canvas;
        }
        canvas.save();
        if (canvas.clipRect(rectF2)) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((a) arrayList.get(size2)).c(canvasE, matrix, i11, bVarB);
            }
        }
        if (z10) {
            jVar.c();
        }
        canvas.restore();
        b0.g gVar2 = r.d.f3000a;
    }

    @Override // a0.a
    public final void o(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        int i11 = 0;
        while (true) {
            ArrayList arrayList2 = this.E;
            if (i11 >= arrayList2.size()) {
                return;
            }
            ((a) arrayList2.get(i11)).d(fVar, i10, arrayList, fVar2);
            i11++;
        }
    }

    @Override // a0.a
    public final void p(boolean z10) {
        super.p(z10);
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((a) obj).p(z10);
        }
    }

    @Override // a0.a
    public final void q(float f) {
        ArrayList arrayList = this.E;
        f fVar = this.p;
        b0.g gVar = r.d.f3000a;
        this.K = f;
        super.q(f);
        u.e eVar = this.D;
        if (eVar != null) {
            r.i iVar = this.o.f3028j;
            f = ((((Float) eVar.f()).floatValue() * fVar.b.n) - fVar.b.l) / ((iVar.m - iVar.l) + 0.01f);
        }
        if (this.D == null) {
            float f8 = fVar.n;
            r.i iVar2 = fVar.b;
            f -= f8 / (iVar2.m - iVar2.l);
        }
        if (fVar.m != 0.0f && !"__container".equals(fVar.c)) {
            f /= fVar.m;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((a) arrayList.get(size)).q(f);
        }
        b0.g gVar2 = r.d.f3000a;
    }
}
