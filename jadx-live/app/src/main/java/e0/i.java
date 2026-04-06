package e0;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import z.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f1865a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f8, float f10) {
        return Math.max(f8, Math.min(f10, f));
    }

    public static int c(int i10) {
        return Math.max(0, Math.min(255, i10));
    }

    public static int d(float f, float f8) {
        int i10 = (int) f;
        int i11 = (int) f8;
        int i12 = i10 / i11;
        int i13 = i10 % i11;
        if (!((i10 ^ i11) >= 0) && i13 != 0) {
            i12--;
        }
        return i10 - (i11 * i12);
    }

    public static void e(r rVar, Path path) {
        Path path2;
        path.reset();
        PointF pointF = rVar.b;
        ArrayList arrayList = rVar.f4054a;
        path.moveTo(pointF.x, pointF.y);
        float f = pointF.x;
        float f8 = pointF.y;
        PointF pointF2 = f1865a;
        pointF2.set(f, f8);
        int i10 = 0;
        while (i10 < arrayList.size()) {
            x.a aVar = (x.a) arrayList.get(i10);
            PointF pointF3 = aVar.f3962a;
            PointF pointF4 = aVar.b;
            PointF pointF5 = aVar.c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i10++;
            path = path2;
        }
        Path path3 = path;
        if (rVar.c) {
            path3.close();
        }
    }

    public static float f(float f, float f8, float f10) {
        return a5.a.a(f8, f, f10, f);
    }

    public static void g(x.f fVar, int i10, ArrayList arrayList, x.f fVar2, t.l lVar) {
        if (fVar.a(i10, lVar.getName())) {
            String name = lVar.getName();
            x.f fVar3 = new x.f(fVar2);
            fVar3.f3969a.add(name);
            x.f fVar4 = new x.f(fVar3);
            fVar4.b = lVar;
            arrayList.add(fVar4);
        }
    }
}
