package t;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import r.a0;
import r.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class q implements f, n, k, u.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f3629a = new Matrix();
    public final Path b = new Path();
    public final w c;
    public final a0.a d;
    public final String e;
    public final boolean f;
    public final u.i g;
    public final u.i h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u.w f3630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f3631j;

    public q(w wVar, a0.a aVar, z.p pVar) {
        this.c = wVar;
        this.d = aVar;
        this.e = pVar.f4052a;
        this.f = pVar.e;
        u.i iVarA = pVar.b.a();
        this.g = iVarA;
        aVar.g(iVarA);
        iVarA.a(this);
        u.i iVarA2 = pVar.c.a();
        this.h = iVarA2;
        aVar.g(iVarA2);
        iVarA2.a(this);
        y.n nVar = pVar.d;
        nVar.getClass();
        u.w wVar2 = new u.w(nVar);
        this.f3630i = wVar2;
        wVar2.a(aVar);
        wVar2.b(this);
    }

    @Override // u.a
    public final void a() {
        this.c.invalidateSelf();
    }

    @Override // t.d
    public final void b(List list, List list2) {
        this.f3631j.b(list, list2);
    }

    @Override // t.f
    public final void c(Canvas canvas, Matrix matrix, int i10, e0.b bVar) {
        float fFloatValue = ((Float) this.g.f()).floatValue();
        float fFloatValue2 = ((Float) this.h.f()).floatValue();
        u.w wVar = this.f3630i;
        float fFloatValue3 = ((Float) wVar.f3739v.f()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) wVar.f3740w.f()).floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            Matrix matrix2 = this.f3629a;
            matrix2.set(matrix);
            float f = i11;
            matrix2.preConcat(wVar.f(f + fFloatValue2));
            this.f3631j.c(canvas, matrix2, (int) (e0.i.f(fFloatValue3, fFloatValue4, f / fFloatValue) * i10), bVar);
        }
    }

    @Override // x.g
    public final void d(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        e0.i.g(fVar, i10, arrayList, fVar2, this);
        for (int i11 = 0; i11 < this.f3631j.f3597i.size(); i11++) {
            d dVar = (d) this.f3631j.f3597i.get(i11);
            if (dVar instanceof l) {
                e0.i.g(fVar, i10, arrayList, fVar2, (l) dVar);
            }
        }
    }

    @Override // x.g
    public final void e(f0.c cVar, Object obj) {
        if (this.f3630i.c(cVar, obj)) {
            return;
        }
        if (obj == a0.f2990s) {
            this.g.k(cVar);
        } else if (obj == a0.f2991t) {
            this.h.k(cVar);
        }
    }

    @Override // t.f
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        this.f3631j.f(rectF, matrix, z10);
    }

    @Override // t.k
    public final void g(ListIterator listIterator) {
        if (this.f3631j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((d) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f3631j = new e(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // t.d
    public final String getName() {
        return this.e;
    }

    @Override // t.n
    public final Path getPath() {
        Path path = this.f3631j.getPath();
        Path path2 = this.b;
        path2.reset();
        float fFloatValue = ((Float) this.g.f()).floatValue();
        float fFloatValue2 = ((Float) this.h.f()).floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            Matrix matrixF = this.f3630i.f(i10 + fFloatValue2);
            Matrix matrix = this.f3629a;
            matrix.set(matrixF);
            path2.addPath(path, matrix);
        }
        return path2;
    }
}
