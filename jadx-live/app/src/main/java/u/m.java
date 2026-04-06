package u;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3719a;
    public final ArrayList b;
    public final List c;

    public m(List<z.j> list) {
        this.c = list;
        this.f3719a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f3719a.add(new r((List) list.get(i10).b.b));
            this.b.add(list.get(i10).c.a());
        }
    }
}
