package y;

import java.util.List;
import u.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class e implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3998a;

    public e(List<f0.a> list) {
        this.f3998a = list;
    }

    @Override // y.o
    public final u.e a() {
        List list = this.f3998a;
        return ((f0.a) list.get(0)).c() ? new p(list) : new u.o(list);
    }

    @Override // y.o
    public final List b() {
        return this.f3998a;
    }

    @Override // y.o
    public final boolean c() {
        List list = this.f3998a;
        return list.size() == 1 && ((f0.a) list.get(0)).c();
    }
}
