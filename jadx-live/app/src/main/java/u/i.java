package u;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class i extends l {
    public i(List<f0.a> list) {
        super(list);
    }

    @Override // u.e
    public final Object g(f0.a aVar, float f) {
        return Float.valueOf(n(aVar, f));
    }

    public final float m() {
        return n(b(), d());
    }

    public final float n(f0.a aVar, float f) {
        float f8;
        Object obj = aVar.b;
        Object obj2 = aVar.b;
        if (obj == null || aVar.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        f0.c cVar = this.e;
        if (cVar != null) {
            f8 = f;
            Float f10 = (Float) cVar.b(aVar.g, aVar.h.floatValue(), (Float) obj2, (Float) aVar.c, f8, e(), this.d);
            if (f10 != null) {
                return f10.floatValue();
            }
        } else {
            f8 = f;
        }
        if (aVar.f1976i == -3987645.8f) {
            aVar.f1976i = ((Float) obj2).floatValue();
        }
        float f11 = aVar.f1976i;
        if (aVar.f1977j == -3987645.8f) {
            aVar.f1977j = ((Float) aVar.c).floatValue();
        }
        return e0.i.f(f11, aVar.f1977j, f8);
    }
}
