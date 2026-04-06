package u;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class s extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f3728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PointF f3729j;
    public final e k;
    public final e l;
    public f0.c m;
    public f0.c n;

    public s(e eVar, e eVar2) {
        super(Collections.EMPTY_LIST);
        this.f3728i = new PointF();
        this.f3729j = new PointF();
        this.k = eVar;
        this.l = eVar2;
        j(this.d);
    }

    @Override // u.e
    public final Object f() {
        return m();
    }

    @Override // u.e
    public final /* bridge */ /* synthetic */ Object g(f0.a aVar, float f) {
        return m();
    }

    @Override // u.e
    public final void j(float f) {
        e eVar = this.k;
        eVar.j(f);
        e eVar2 = this.l;
        eVar2.j(f);
        this.f3728i.set(((Float) eVar.f()).floatValue(), ((Float) eVar2.f()).floatValue());
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f3716a;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i10)).a();
            i10++;
        }
    }

    public final PointF m() {
        Float f;
        e eVar;
        f0.a aVarB;
        e eVar2;
        f0.a aVarB2;
        Float f8 = null;
        if (this.m == null || (aVarB2 = (eVar2 = this.k).b()) == null) {
            f = null;
        } else {
            Float f10 = aVarB2.h;
            f0.c cVar = this.m;
            float f11 = aVarB2.g;
            f = (Float) cVar.b(f11, f10 == null ? f11 : f10.floatValue(), (Float) aVarB2.b, (Float) aVarB2.c, eVar2.d(), eVar2.e(), eVar2.d);
        }
        if (this.n != null && (aVarB = (eVar = this.l).b()) != null) {
            Float f12 = aVarB.h;
            f0.c cVar2 = this.n;
            float f13 = aVarB.g;
            f8 = (Float) cVar2.b(f13, f12 == null ? f13 : f12.floatValue(), (Float) aVarB.b, (Float) aVarB.c, eVar.d(), eVar.e(), eVar.d);
        }
        PointF pointF = this.f3728i;
        PointF pointF2 = this.f3729j;
        if (f == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f.floatValue(), 0.0f);
        }
        if (f8 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f8.floatValue());
        return pointF2;
    }
}
