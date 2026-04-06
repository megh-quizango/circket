package p3;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends b {
    public final /* synthetic */ int l = 0;
    public final Iterator m;
    public final /* synthetic */ Object n;

    public k1(Iterator it, o3.o oVar) {
        this.m = it;
        this.n = oVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p3.b
    public final Object a() {
        Object next;
        Object next2;
        switch (this.l) {
            case 0:
                do {
                    Iterator it = this.m;
                    if (!it.hasNext()) {
                        this.f2829j = 3;
                    } else {
                        next = it.next();
                    }
                    break;
                } while (!((o3.o) this.n).apply(next));
                break;
            default:
                do {
                    Iterator it2 = this.m;
                    if (!it2.hasNext()) {
                        this.f2829j = 3;
                    } else {
                        next2 = it2.next();
                    }
                    break;
                } while (!((u2) this.n).m.contains(next2));
                break;
        }
        return null;
    }

    public k1(u2 u2Var) {
        this.n = u2Var;
        this.m = u2Var.l.iterator();
    }
}
