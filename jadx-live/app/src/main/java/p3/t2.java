package p3;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t2 extends b {
    public final Iterator l;
    public final Iterator m;
    public final /* synthetic */ u2 n;

    public t2(u2 u2Var) {
        this.n = u2Var;
        this.l = u2Var.l.iterator();
        this.m = u2Var.m.iterator();
    }

    @Override // p3.b
    public final Object a() {
        Object next;
        Iterator it = this.l;
        if (it.hasNext()) {
            return it.next();
        }
        do {
            Iterator it2 = this.m;
            if (!it2.hasNext()) {
                this.f2829j = 3;
                return null;
            }
            next = it2.next();
        } while (this.n.l.contains(next));
        return next;
    }
}
