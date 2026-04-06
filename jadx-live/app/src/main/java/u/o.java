package u;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class o extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f3722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f3723j;
    public final float[] k;
    public final PathMeasure l;
    public n m;

    public o(List<? extends f0.a> list) {
        super(list);
        this.f3722i = new PointF();
        this.f3723j = new float[2];
        this.k = new float[2];
        this.l = new PathMeasure();
    }

    @Override // u.e
    public final Object g(f0.a aVar, float f) {
        float f8;
        n nVar = (n) aVar;
        Path path = nVar.f3720q;
        f0.c cVar = this.e;
        if (cVar == null || aVar.h == null) {
            f8 = f;
        } else {
            f8 = f;
            PointF pointF = (PointF) cVar.b(nVar.g, nVar.h.floatValue(), (PointF) nVar.b, (PointF) nVar.c, e(), f8, this.d);
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) aVar.b;
        }
        n nVar2 = this.m;
        PathMeasure pathMeasure = this.l;
        if (nVar2 != nVar) {
            pathMeasure.setPath(path, false);
            this.m = nVar;
        }
        float length = pathMeasure.getLength();
        float f10 = f8 * length;
        float[] fArr = this.f3723j;
        float[] fArr2 = this.k;
        pathMeasure.getPosTan(f10, fArr, fArr2);
        float f11 = fArr[0];
        float f12 = fArr[1];
        PointF pointF2 = this.f3722i;
        pointF2.set(f11, f12);
        if (f10 < 0.0f) {
            pointF2.offset(fArr2[0] * f10, fArr2[1] * f10);
            return pointF2;
        }
        if (f10 > length) {
            float f13 = f10 - length;
            pointF2.offset(fArr2[0] * f13, fArr2[1] * f13);
        }
        return pointF2;
    }
}
