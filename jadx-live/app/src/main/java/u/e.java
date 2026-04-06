package u;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import s0.m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    public final b c;
    public f0.c e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3716a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    public Object f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public e(List list) {
        b dVar;
        if (list.isEmpty()) {
            dVar = new m0(5);
        } else {
            dVar = list.size() == 1 ? new d(list) : new c(list);
        }
        this.c = dVar;
    }

    public final void a(a aVar) {
        this.f3716a.add(aVar);
    }

    public final f0.a b() {
        b0.g gVar = r.d.f3000a;
        return this.c.c();
    }

    public float c() {
        if (this.h == -1.0f) {
            this.h = this.c.h();
        }
        return this.h;
    }

    public final float d() {
        Interpolator interpolator;
        f0.a aVarB = b();
        if (aVarB == null || aVarB.c() || (interpolator = aVarB.d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(e());
    }

    public final float e() {
        if (this.b) {
            return 0.0f;
        }
        f0.a aVarB = b();
        if (aVarB.c()) {
            return 0.0f;
        }
        return (this.d - aVarB.b()) / (aVarB.a() - aVarB.b());
    }

    public Object f() {
        float fE = e();
        if (this.e == null && this.c.b(fE) && !l()) {
            return this.f;
        }
        f0.a aVarB = b();
        Interpolator interpolator = aVarB.e;
        Interpolator interpolator2 = aVarB.f;
        Object objG = (interpolator == null || interpolator2 == null) ? g(aVarB, d()) : h(aVarB, fE, interpolator.getInterpolation(fE), interpolator2.getInterpolation(fE));
        this.f = objG;
        return objG;
    }

    public abstract Object g(f0.a aVar, float f);

    public Object h(f0.a aVar, float f, float f8, float f10) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        ArrayList arrayList = this.f3716a;
        b0.g gVar = r.d.f3000a;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((a) arrayList.get(i10)).a();
        }
        b0.g gVar2 = r.d.f3000a;
    }

    public void j(float f) {
        b0.g gVar = r.d.f3000a;
        b bVar = this.c;
        if (bVar.isEmpty()) {
            return;
        }
        if (this.g == -1.0f) {
            this.g = bVar.g();
        }
        float f8 = this.g;
        if (f < f8) {
            if (f8 == -1.0f) {
                this.g = bVar.g();
            }
            f = this.g;
        } else if (f > c()) {
            f = c();
        }
        if (f == this.d) {
            return;
        }
        this.d = f;
        if (bVar.d(f)) {
            i();
        }
    }

    public final void k(f0.c cVar) {
        f0.c cVar2 = this.e;
        if (cVar2 != null) {
            cVar2.getClass();
        }
        this.e = cVar;
    }

    public boolean l() {
        return false;
    }
}
