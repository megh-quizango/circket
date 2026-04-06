package u;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class q extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f0.d f3725i;

    public q(List<f0.a> list) {
        super(list);
        this.f3725i = new f0.d();
    }

    @Override // u.e
    public final Object g(f0.a aVar, float f) {
        Object obj;
        float f8;
        Object obj2 = aVar.b;
        if (obj2 == null || (obj = aVar.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        f0.d dVar = (f0.d) obj2;
        f0.d dVar2 = (f0.d) obj;
        f0.c cVar = this.e;
        if (cVar != null) {
            f8 = f;
            f0.d dVar3 = (f0.d) cVar.b(aVar.g, aVar.h.floatValue(), dVar, dVar2, f8, e(), this.d);
            if (dVar3 != null) {
                return dVar3;
            }
        } else {
            f8 = f;
        }
        float f10 = e0.i.f(dVar.f1980a, dVar2.f1980a, f8);
        float f11 = e0.i.f(dVar.b, dVar2.b, f8);
        f0.d dVar4 = this.f3725i;
        dVar4.f1980a = f10;
        dVar4.b = f11;
        return dVar4;
    }
}
