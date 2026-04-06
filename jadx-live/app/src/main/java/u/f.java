package u;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class f extends l {
    public f(List<f0.a> list) {
        super(list);
    }

    @Override // u.e
    public final Object g(f0.a aVar, float f) {
        return Integer.valueOf(m(aVar, f));
    }

    public final int m(f0.a aVar, float f) {
        float f8;
        Float f10;
        Object obj = aVar.b;
        Object obj2 = aVar.b;
        if (obj == null || aVar.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        f0.c cVar = this.e;
        if (cVar == null || (f10 = aVar.h) == null) {
            f8 = f;
        } else {
            f8 = f;
            Integer num = (Integer) cVar.b(aVar.g, f10.floatValue(), (Integer) obj2, (Integer) aVar.c, f8, e(), this.d);
            if (num != null) {
                return num.intValue();
            }
        }
        return e0.c.c(e0.i.b(f8, 0.0f, 1.0f), ((Integer) obj2).intValue(), ((Integer) aVar.c).intValue());
    }
}
