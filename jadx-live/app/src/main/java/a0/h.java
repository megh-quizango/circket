package a0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import r.a0;
import r.w;
import z.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends a {
    public final t.e D;
    public final b E;
    public final u.h F;

    public h(w wVar, f fVar, b bVar, r.i iVar) {
        super(wVar, fVar);
        this.E = bVar;
        t.e eVar = new t.e(wVar, this, new t("__container", fVar.f76a, false), iVar);
        this.D = eVar;
        List list = Collections.EMPTY_LIST;
        eVar.b(list, list);
        c0.i iVar2 = this.p.f86x;
        if (iVar2 != null) {
            this.F = new u.h(this, this, iVar2);
        }
    }

    @Override // a0.a, x.g
    public final void e(f0.c cVar, Object obj) {
        super.e(cVar, obj);
        PointF pointF = a0.f2985a;
        u.h hVar = this.F;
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
        this.D.f(rectF, this.n, z10);
    }

    @Override // a0.a
    public final void j(Canvas canvas, Matrix matrix, int i10, e0.b bVar) {
        u.h hVar = this.F;
        if (hVar != null) {
            bVar = hVar.b(matrix, i10);
        }
        this.D.c(canvas, matrix, i10, bVar);
    }

    @Override // a0.a
    public final z.a k() {
        z.a aVar = this.p.f85w;
        return aVar != null ? aVar : this.E.p.f85w;
    }

    @Override // a0.a
    public final void o(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        this.D.d(fVar, i10, arrayList, fVar2);
    }
}
