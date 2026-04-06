package z;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4054a;
    public PointF b;
    public boolean c;

    public r(PointF pointF, boolean z10, List<x.a> list) {
        this.b = pointF;
        this.c = z10;
        this.f4054a = new ArrayList(list);
    }

    public final void a(float f, float f8) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f, f8);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapeData{numCurves=");
        sb.append(this.f4054a.size());
        sb.append("closed=");
        return a5.a.n(sb, this.c, '}');
    }

    public r() {
        this.f4054a = new ArrayList();
    }
}
