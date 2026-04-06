package ea;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class k1 extends n1 implements t {
    public final boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(i1 i1Var) {
        super(true);
        boolean z10 = true;
        J(i1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n1.k;
        o oVar = (o) atomicReferenceFieldUpdater.get(this);
        p pVar = oVar instanceof p ? (p) oVar : null;
        if (pVar == null) {
            z10 = false;
            break;
        }
        n1 n1VarH = pVar.h();
        while (!n1VarH.E()) {
            o oVar2 = (o) atomicReferenceFieldUpdater.get(n1VarH);
            p pVar2 = oVar2 instanceof p ? (p) oVar2 : null;
            if (pVar2 == null) {
                z10 = false;
                break;
            }
            n1VarH = pVar2.h();
        }
        this.l = z10;
    }

    @Override // ea.n1
    public final boolean E() {
        return this.l;
    }

    @Override // ea.n1
    public final boolean F() {
        return true;
    }
}
