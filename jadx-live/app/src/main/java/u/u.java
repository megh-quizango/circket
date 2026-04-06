package u;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class u extends l {
    public u(List<f0.a> list) {
        super(list);
    }

    @Override // u.e
    public final Object g(f0.a aVar, float f) {
        Object obj;
        Object obj2 = aVar.b;
        f0.c cVar = this.e;
        if (cVar == null) {
            return (f != 1.0f || (obj = aVar.c) == null) ? (x.c) obj2 : (x.c) obj;
        }
        float f8 = aVar.g;
        Float f10 = aVar.h;
        float fFloatValue = f10 == null ? Float.MAX_VALUE : f10.floatValue();
        x.c cVar2 = (x.c) obj2;
        Object obj3 = aVar.c;
        return (x.c) cVar.b(f8, fFloatValue, cVar2, obj3 == null ? cVar2 : (x.c) obj3, f, d(), this.d);
    }
}
