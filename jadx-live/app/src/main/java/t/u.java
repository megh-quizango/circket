package t;

import java.util.ArrayList;
import java.util.List;
import z.y;
import z.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class u implements d, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3639a;
    public final ArrayList b = new ArrayList();
    public final y c;
    public final u.i d;
    public final u.i e;
    public final u.i f;

    public u(a0.a aVar, z zVar) {
        zVar.getClass();
        this.f3639a = zVar.e;
        this.c = zVar.f4064a;
        u.i iVarA = zVar.b.a();
        this.d = iVarA;
        u.i iVarA2 = zVar.c.a();
        this.e = iVarA2;
        u.i iVarA3 = zVar.d.a();
        this.f = iVarA3;
        aVar.g(iVarA);
        aVar.g(iVarA2);
        aVar.g(iVarA3);
        iVarA.a(this);
        iVarA2.a(this);
        iVarA3.a(this);
    }

    @Override // u.a
    public final void a() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((u.a) arrayList.get(i10)).a();
            i10++;
        }
    }

    @Override // t.d
    public final void b(List list, List list2) {
    }

    public final void d(u.a aVar) {
        this.b.add(aVar);
    }
}
