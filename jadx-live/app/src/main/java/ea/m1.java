package ea;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m1 extends ja.l implements r0, d1 {
    public n1 m;

    @Override // ea.d1
    public final s1 b() {
        return null;
    }

    @Override // ea.r0
    public final void dispose() {
        n1 n1VarH = h();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n1.f1955j;
            Object obj = atomicReferenceFieldUpdater.get(n1VarH);
            if (obj instanceof m1) {
                if (obj != this) {
                    return;
                }
                u0 u0Var = p1.g;
                while (!atomicReferenceFieldUpdater.compareAndSet(n1VarH, obj, u0Var)) {
                    if (atomicReferenceFieldUpdater.get(n1VarH) != obj) {
                        break;
                    }
                }
                return;
            }
            if (!(obj instanceof d1) || ((d1) obj).b() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = ja.l.f2431j;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof ja.s) {
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                kotlin.jvm.internal.s.e(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                ja.l lVar = (ja.l) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = ja.l.l;
                ja.s sVar = (ja.s) atomicReferenceFieldUpdater3.get(lVar);
                if (sVar == null) {
                    sVar = new ja.s(lVar);
                    atomicReferenceFieldUpdater3.set(lVar, sVar);
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, sVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                lVar.d();
                return;
            }
        }
    }

    public i1 getParent() {
        return h();
    }

    public final n1 h() {
        n1 n1Var = this.m;
        if (n1Var != null) {
            return n1Var;
        }
        kotlin.jvm.internal.s.o("job");
        throw null;
    }

    public abstract boolean i();

    @Override // ea.d1
    public final boolean isActive() {
        return true;
    }

    public abstract void j(Throwable th);

    @Override // ja.l
    public final String toString() {
        return getClass().getSimpleName() + '@' + f0.w(this) + "[job@" + f0.w(h()) + ']';
    }
}
