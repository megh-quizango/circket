package u;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class p extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f3724i;

    public p(List<f0.a> list) {
        super(list);
        this.f3724i = new PointF();
    }

    @Override // u.e
    public final Object g(f0.a aVar, float f) {
        return h(aVar, f, f, f);
    }

    @Override // u.e
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final PointF h(f0.a aVar, float f, float f8, float f10) {
        Object obj;
        PointF pointF;
        Object obj2 = aVar.b;
        if (obj2 == null || (obj = aVar.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) obj2;
        PointF pointF3 = (PointF) obj;
        f0.c cVar = this.e;
        if (cVar != null && (pointF = (PointF) cVar.b(aVar.g, aVar.h.floatValue(), pointF2, pointF3, f, e(), this.d)) != null) {
            return pointF;
        }
        float f11 = pointF2.x;
        float fA = a5.a.a(pointF3.x, f11, f8, f11);
        float f12 = pointF2.y;
        float fA2 = a5.a.a(pointF3.y, f12, f10, f12);
        PointF pointF4 = this.f3724i;
        pointF4.set(fA, fA2);
        return pointF4;
    }
}
