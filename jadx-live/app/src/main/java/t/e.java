package t;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import e0.j;
import java.util.ArrayList;
import java.util.List;
import r.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class e implements f, n, u.a, x.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j.a f3596a;
    public final RectF b;
    public final e0.j c;
    public final Matrix d;
    public final Path e;
    public final RectF f;
    public final String g;
    public final boolean h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w f3598j;
    public ArrayList k;
    public final u.w l;

    public e(w wVar, a0.a aVar, z.t tVar, r.i iVar) {
        y.n nVar;
        String str = tVar.f4056a;
        boolean z10 = tVar.c;
        List list = tVar.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            d dVarA = ((z.c) list.get(i11)).a(wVar, iVar, aVar);
            if (dVarA != null) {
                arrayList.add(dVarA);
            }
        }
        while (true) {
            if (i10 >= list.size()) {
                nVar = null;
                break;
            }
            z.c cVar = (z.c) list.get(i10);
            if (cVar instanceof y.n) {
                nVar = (y.n) cVar;
                break;
            }
            i10++;
        }
        this(wVar, aVar, str, z10, arrayList, nVar);
    }

    @Override // u.a
    public final void a() {
        this.f3598j.invalidateSelf();
    }

    @Override // t.d
    public final void b(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f3597i;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            d dVar = (d) arrayList.get(size2);
            dVar.b(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(dVar);
        }
    }

    @Override // t.f
    public final void c(Canvas canvas, Matrix matrix, int i10, e0.b bVar) {
        if (this.h) {
            return;
        }
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        u.w wVar = this.l;
        if (wVar != null) {
            matrix2.preConcat(wVar.e());
            i10 = (int) (((((wVar.p == null ? 100 : ((Integer) r1.f()).intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        w wVar2 = this.f3598j;
        boolean z10 = (wVar2.D && h() && i10 != 255) || (bVar != null && wVar2.E && h());
        int i11 = z10 ? 255 : i10;
        e0.j jVar = this.c;
        if (z10) {
            RectF rectF = this.b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            f(rectF, matrix, true);
            j.a aVar = this.f3596a;
            aVar.f1879a = i10;
            if (bVar != null) {
                if (Color.alpha(bVar.d) > 0) {
                    aVar.b = bVar;
                } else {
                    aVar.b = null;
                }
                bVar = null;
            } else {
                aVar.b = null;
            }
            canvas = jVar.e(canvas, rectF, aVar);
        } else if (bVar != null) {
            e0.b bVar2 = new e0.b(bVar);
            bVar2.b(i11);
            bVar = bVar2;
        }
        ArrayList arrayList = this.f3597i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof f) {
                ((f) obj).c(canvas, matrix2, i11, bVar);
            }
        }
        if (z10) {
            jVar.c();
        }
    }

    @Override // x.g
    public final void d(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        String str = this.g;
        if (!fVar.c(i10, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            x.f fVar3 = new x.f(fVar2);
            fVar3.f3969a.add(str);
            if (fVar.a(i10, str)) {
                x.f fVar4 = new x.f(fVar3);
                fVar4.b = this;
                arrayList.add(fVar4);
            }
            fVar2 = fVar3;
        }
        if (!fVar.d(i10, str)) {
            return;
        }
        int iB = fVar.b(i10, str) + i10;
        int i11 = 0;
        while (true) {
            ArrayList arrayList2 = this.f3597i;
            if (i11 >= arrayList2.size()) {
                return;
            }
            d dVar = (d) arrayList2.get(i11);
            if (dVar instanceof x.g) {
                ((x.g) dVar).d(fVar, iB, arrayList, fVar2);
            }
            i11++;
        }
    }

    @Override // x.g
    public final void e(f0.c cVar, Object obj) {
        u.w wVar = this.l;
        if (wVar != null) {
            wVar.c(cVar, obj);
        }
    }

    @Override // t.f
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        u.w wVar = this.l;
        if (wVar != null) {
            matrix2.preConcat(wVar.e());
        }
        RectF rectF2 = this.f;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.f3597i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList.get(size);
            if (dVar instanceof f) {
                ((f) dVar).f(rectF2, matrix2, z10);
                rectF.union(rectF2);
            }
        }
    }

    public final List g() {
        if (this.k == null) {
            this.k = new ArrayList();
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.f3597i;
                if (i10 >= arrayList.size()) {
                    break;
                }
                d dVar = (d) arrayList.get(i10);
                if (dVar instanceof n) {
                    this.k.add((n) dVar);
                }
                i10++;
            }
        }
        return this.k;
    }

    @Override // t.d
    public final String getName() {
        throw null;
    }

    @Override // t.n
    public final Path getPath() {
        Matrix matrix = this.d;
        matrix.reset();
        u.w wVar = this.l;
        if (wVar != null) {
            matrix.set(wVar.e());
        }
        Path path = this.e;
        path.reset();
        if (!this.h) {
            ArrayList arrayList = this.f3597i;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                d dVar = (d) arrayList.get(size);
                if (dVar instanceof n) {
                    path.addPath(((n) dVar).getPath(), matrix);
                }
            }
        }
        return path;
    }

    public final boolean h() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f3597i;
            if (i10 >= arrayList.size()) {
                return false;
            }
            if ((arrayList.get(i10) instanceof f) && (i11 = i11 + 1) >= 2) {
                return true;
            }
            i10++;
        }
    }

    public e(w wVar, a0.a aVar, String str, boolean z10, ArrayList arrayList, y.n nVar) {
        this.f3596a = new j.a();
        this.b = new RectF();
        this.c = new e0.j();
        this.d = new Matrix();
        this.e = new Path();
        this.f = new RectF();
        this.g = str;
        this.f3598j = wVar;
        this.h = z10;
        this.f3597i = arrayList;
        if (nVar != null) {
            u.w wVar2 = new u.w(nVar);
            this.l = wVar2;
            wVar2.a(aVar);
            wVar2.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList.get(size);
            if (dVar instanceof k) {
                arrayList2.add((k) dVar);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((k) arrayList2.get(size2)).g(arrayList.listIterator(arrayList.size()));
        }
    }
}
