package z;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class t implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4056a;
    public final List b;
    public final boolean c;

    public t(String str, List<c> list, boolean z10) {
        this.f4056a = str;
        this.b = list;
        this.c = z10;
    }

    @Override // z.c
    public final t.d a(r.w wVar, r.i iVar, a0.a aVar) {
        return new t.e(wVar, aVar, this, iVar);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f4056a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
