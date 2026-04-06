package u;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class n extends f0.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Path f3720q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final f0.a f3721r;

    public n(r.i iVar, f0.a aVar) {
        super(iVar, (PointF) aVar.b, (PointF) aVar.c, aVar.d, aVar.e, aVar.f, aVar.g, aVar.h);
        this.f3721r = aVar;
        d();
    }

    public final void d() {
        Object obj;
        Object obj2 = this.c;
        Object obj3 = this.b;
        boolean z10 = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 == null || (obj = this.c) == null || z10) {
            return;
        }
        PointF pointF = (PointF) obj3;
        PointF pointF2 = (PointF) obj;
        f0.a aVar = this.f3721r;
        PointF pointF3 = aVar.o;
        PointF pointF4 = aVar.p;
        Matrix matrix = e0.l.f1881a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f = pointF3.x + pointF.x;
            float f8 = pointF.y + pointF3.y;
            float f10 = pointF2.x;
            float f11 = f10 + pointF4.x;
            float f12 = pointF2.y;
            path.cubicTo(f, f8, f11, f12 + pointF4.y, f10, f12);
        }
        this.f3720q = path;
    }
}
