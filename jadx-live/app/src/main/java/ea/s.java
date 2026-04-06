package ea;

import ea.n1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends n1 implements r {
    public s(i1 i1Var) {
        super(true);
        J(i1Var);
    }

    public final Object a0(i9.e eVar) {
        Object objA;
        while (true) {
            Object obj = n1.f1955j.get(this);
            if (obj instanceof d1) {
                if (W(obj) >= 0) {
                    n1.a aVar = new n1.a(j9.f.b(eVar), this);
                    aVar.u();
                    aVar.w(new s0(f0.G(this, true, new x1(aVar))));
                    objA = aVar.t();
                    j9.a aVar2 = j9.a.f2417j;
                    break;
                }
            } else {
                if (obj instanceof v) {
                    throw ((v) obj).f1969a;
                }
                objA = p1.a(obj);
            }
        }
        j9.a aVar3 = j9.a.f2417j;
        return objA;
    }
}
