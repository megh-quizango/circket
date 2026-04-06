package u;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class k extends l {
    public k(List<f0.a> list) {
        super(list);
    }

    @Override // u.e
    public final Object g(f0.a aVar, float f) {
        int i10;
        float f8;
        int iIntValue;
        Object obj = aVar.b;
        if (obj == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        Object obj2 = aVar.c;
        if (obj2 == null) {
            if (aVar.k == 784923401) {
                aVar.k = ((Integer) obj).intValue();
            }
            i10 = aVar.k;
        } else {
            if (aVar.l == 784923401) {
                aVar.l = ((Integer) obj2).intValue();
            }
            i10 = aVar.l;
        }
        f0.c cVar = this.e;
        if (cVar != null) {
            f8 = f;
            Integer num = (Integer) cVar.b(aVar.g, aVar.h.floatValue(), (Integer) obj, Integer.valueOf(i10), f8, e(), this.d);
            if (num != null) {
                iIntValue = num.intValue();
            }
            return Integer.valueOf(iIntValue);
        }
        f8 = f;
        if (aVar.k == 784923401) {
            aVar.k = ((Integer) obj).intValue();
        }
        int i11 = aVar.k;
        PointF pointF = e0.i.f1865a;
        iIntValue = (int) (((i10 - i11) * f8) + i11);
        return Integer.valueOf(iIntValue);
    }
}
