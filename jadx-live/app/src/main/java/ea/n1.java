package ea;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class n1 implements i1, q, w1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f1955j = AtomicReferenceFieldUpdater.newUpdater(n1.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(n1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends k {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final n1 f1956r;

        public a(i9.e<Object> eVar, n1 n1Var) {
            super(eVar, 1);
            this.f1956r = n1Var;
        }

        @Override // ea.k
        public final Throwable r(n1 n1Var) {
            Throwable thC;
            n1 n1Var2 = this.f1956r;
            n1Var2.getClass();
            Object obj = n1.f1955j.get(n1Var2);
            return (!(obj instanceof c) || (thC = ((c) obj).c()) == null) ? obj instanceof v ? ((v) obj).f1969a : n1Var.d() : thC;
        }

        @Override // ea.k
        public final String z() {
            return "AwaitContinuation";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends m1 {
        public final n1 n;
        public final c o;
        public final p p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Object f1957q;

        public b(n1 n1Var, c cVar, p pVar, Object obj) {
            this.n = n1Var;
            this.o = cVar;
            this.p = pVar;
            this.f1957q = obj;
        }

        @Override // ea.m1
        public final boolean i() {
            return false;
        }

        @Override // ea.m1
        public final void j(Throwable th) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n1.f1955j;
            n1 n1Var = this.n;
            n1Var.getClass();
            p pVar = this.p;
            p pVarQ = n1.Q(pVar);
            c cVar = this.o;
            Object obj = this.f1957q;
            if (pVarQ == null || !n1Var.Z(cVar, pVarQ, obj)) {
                s1 s1Var = cVar.f1958j;
                s1Var.getClass();
                s1Var.c(new ja.i(2), 2);
                p pVarQ2 = n1.Q(pVar);
                if (pVarQ2 == null || !n1Var.Z(cVar, pVarQ2, obj)) {
                    n1Var.t(n1Var.C(cVar, obj));
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c implements d1 {
        public static final /* synthetic */ AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final s1 f1958j;

        public c(s1 s1Var, boolean z10, Throwable th) {
            this.f1958j = s1Var;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        public final void a(Throwable th) {
            Throwable thC = c();
            if (thC == null) {
                l.set(this, th);
                return;
            }
            if (th == thC) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th);
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (obj instanceof ArrayList) {
                    ((ArrayList) obj).add(th);
                    return;
                } else {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
            }
            if (th == obj) {
                return;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(obj);
            arrayList.add(th);
            atomicReferenceFieldUpdater.set(this, arrayList);
        }

        @Override // ea.d1
        public final s1 b() {
            return this.f1958j;
        }

        public final Throwable c() {
            return (Throwable) l.get(this);
        }

        public final boolean d() {
            return c() != null;
        }

        public final ArrayList e(Throwable th) {
            ArrayList arrayList;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                arrayList = new ArrayList(4);
            } else if (obj instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(obj);
                arrayList = arrayList2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
                arrayList = (ArrayList) obj;
            }
            Throwable thC = c();
            if (thC != null) {
                arrayList.add(0, thC);
            }
            if (th != null && !th.equals(thC)) {
                arrayList.add(th);
            }
            atomicReferenceFieldUpdater.set(this, p1.e);
            return arrayList;
        }

        @Override // ea.d1
        public final boolean isActive() {
            return c() == null;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Finishing[cancelling=");
            sb.append(d());
            sb.append(", completing=");
            sb.append(k.get(this) != 0);
            sb.append(", rootCause=");
            sb.append(c());
            sb.append(", exceptions=");
            sb.append(m.get(this));
            sb.append(", list=");
            sb.append(this.f1958j);
            sb.append(']');
            return sb.toString();
        }
    }

    public n1(boolean z10) {
        this._state$volatile = z10 ? p1.g : p1.f;
    }

    public static p Q(ja.l lVar) {
        while (lVar.g()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ja.l.k;
            ja.l lVarD = lVar.d();
            if (lVarD == null) {
                Object obj = atomicReferenceFieldUpdater.get(lVar);
                while (true) {
                    lVar = (ja.l) obj;
                    if (!lVar.g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVar);
                }
            } else {
                lVar = lVarD;
            }
        }
        while (true) {
            lVar = lVar.f();
            if (!lVar.g()) {
                if (lVar instanceof p) {
                    return (p) lVar;
                }
                if (lVar instanceof s1) {
                    return null;
                }
            }
        }
    }

    public static String X(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof d1 ? ((d1) obj).isActive() ? "Active" : "New" : obj instanceof v ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.d() ? "Cancelling" : c.k.get(cVar) != 0 ? "Completing" : "Active";
    }

    public final void A(d1 d1Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
        o oVar = (o) atomicReferenceFieldUpdater.get(this);
        if (oVar != null) {
            oVar.dispose();
            atomicReferenceFieldUpdater.set(this, u1.f1968j);
        }
        w wVar = null;
        v vVar = obj instanceof v ? (v) obj : null;
        Throwable th = vVar != null ? vVar.f1969a : null;
        if (d1Var instanceof m1) {
            try {
                ((m1) d1Var).j(th);
                return;
            } catch (Throwable th2) {
                I(new w("Exception in completion handler " + d1Var + " for " + this, th2));
                return;
            }
        }
        s1 s1VarB = d1Var.b();
        if (s1VarB != null) {
            s1VarB.c(new ja.i(1), 1);
            Object obj2 = ja.l.f2431j.get(s1VarB);
            kotlin.jvm.internal.s.e(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (ja.l lVarF = (ja.l) obj2; !lVarF.equals(s1VarB); lVarF = lVarF.f()) {
                if (lVarF instanceof m1) {
                    try {
                        ((m1) lVarF).j(th);
                    } catch (Throwable th3) {
                        if (wVar != null) {
                            d9.g.a(wVar, th3);
                        } else {
                            wVar = new w("Exception in completion handler " + lVarF + " for " + this, th3);
                        }
                    }
                }
            }
            if (wVar != null) {
                I(wVar);
            }
        }
    }

    public final Throwable B(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        n1 n1Var = (n1) ((w1) obj);
        Object obj2 = f1955j.get(n1Var);
        if (obj2 instanceof c) {
            thC = ((c) obj2).c();
        } else if (obj2 instanceof v) {
            thC = ((v) obj2).f1969a;
        } else {
            if (obj2 instanceof d1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new j1("Parent job is ".concat(X(obj2)), thC, n1Var) : cancellationException;
    }

    public final Object C(c cVar, Object obj) {
        Throwable thD;
        v vVar = obj instanceof v ? (v) obj : null;
        Throwable th = vVar != null ? vVar.f1969a : null;
        synchronized (cVar) {
            cVar.d();
            ArrayList arrayListE = cVar.e(th);
            thD = D(cVar, arrayListE);
            if (thD != null && arrayListE.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListE.size()));
                int size = arrayListE.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayListE.get(i10);
                    i10++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != thD && th2 != thD && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        d9.g.a(thD, th2);
                    }
                }
            }
        }
        if (thD != null && thD != th) {
            obj = new v(thD, false, 2, null);
        }
        if (thD != null && (x(thD) || H(thD))) {
            kotlin.jvm.internal.s.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            v.b.compareAndSet((v) obj, 0, 1);
        }
        S(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1955j;
        Object e1Var = obj instanceof d1 ? new e1((d1) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, cVar, e1Var) && atomicReferenceFieldUpdater.get(this) == cVar) {
        }
        A(cVar, obj);
        return obj;
    }

    public final Throwable D(c cVar, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (cVar.d()) {
                return new j1(y(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i11);
            i11++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof f2) {
            int size2 = arrayList.size();
            while (true) {
                if (i10 >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i10);
                i10++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof f2)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean E() {
        return true;
    }

    public boolean F() {
        return this instanceof s;
    }

    public final s1 G(d1 d1Var) {
        s1 s1VarB = d1Var.b();
        if (s1VarB != null) {
            return s1VarB;
        }
        if (d1Var instanceof u0) {
            return new s1();
        }
        if (d1Var instanceof m1) {
            V((m1) d1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + d1Var).toString());
    }

    public boolean H(Throwable th) {
        return false;
    }

    public void I(w wVar) {
        throw wVar;
    }

    public final void J(i1 i1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
        u1 u1Var = u1.f1968j;
        if (i1Var == null) {
            atomicReferenceFieldUpdater.set(this, u1Var);
            return;
        }
        i1Var.start();
        o oVarB = i1Var.b(this);
        atomicReferenceFieldUpdater.set(this, oVarB);
        if (L()) {
            oVarB.dispose();
            atomicReferenceFieldUpdater.set(this, u1Var);
        }
    }

    public final r0 K(boolean z10, m1 m1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        u1 u1Var;
        boolean z11;
        boolean zC;
        m1Var.m = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f1955j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z12 = obj instanceof u0;
            u1Var = u1.f1968j;
            z11 = true;
            if (!z12) {
                if (!(obj instanceof d1)) {
                    z11 = false;
                    break;
                }
                d1 d1Var = (d1) obj;
                s1 s1VarB = d1Var.b();
                if (s1VarB == null) {
                    V((m1) obj);
                } else {
                    if (m1Var.i()) {
                        c cVar = d1Var instanceof c ? (c) d1Var : null;
                        Throwable thC = cVar != null ? cVar.c() : null;
                        if (thC == null) {
                            zC = s1VarB.c(m1Var, 5);
                        } else if (z10) {
                            m1Var.j(thC);
                            return u1Var;
                        }
                    } else {
                        zC = s1VarB.c(m1Var, 1);
                    }
                    if (zC) {
                        break;
                    }
                }
            } else {
                u0 u0Var = (u0) obj;
                if (u0Var.f1967j) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, m1Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                U(u0Var);
            }
        }
        if (z11) {
            return m1Var;
        }
        if (z10) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            v vVar = obj2 instanceof v ? (v) obj2 : null;
            m1Var.j(vVar != null ? vVar.f1969a : null);
        }
        return u1Var;
    }

    public final boolean L() {
        return !(f1955j.get(this) instanceof d1);
    }

    public boolean M() {
        return this instanceof d;
    }

    public final boolean N(Object obj) {
        Object objY;
        do {
            objY = Y(f1955j.get(this), obj);
            if (objY == p1.f1962a) {
                return false;
            }
            if (objY == p1.b) {
                return true;
            }
        } while (objY == p1.c);
        t(objY);
        return true;
    }

    public final Object O(Object obj) {
        Object objY;
        do {
            objY = Y(f1955j.get(this), obj);
            if (objY == p1.f1962a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                v vVar = obj instanceof v ? (v) obj : null;
                throw new IllegalStateException(str, vVar != null ? vVar.f1969a : null);
            }
        } while (objY == p1.c);
        return objY;
    }

    public String P() {
        return getClass().getSimpleName();
    }

    public final void R(s1 s1Var, Throwable th) {
        s1Var.getClass();
        s1Var.c(new ja.i(4), 4);
        Object obj = ja.l.f2431j.get(s1Var);
        kotlin.jvm.internal.s.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        w wVar = null;
        for (ja.l lVarF = (ja.l) obj; !lVarF.equals(s1Var); lVarF = lVarF.f()) {
            if ((lVarF instanceof m1) && ((m1) lVarF).i()) {
                try {
                    ((m1) lVarF).j(th);
                } catch (Throwable th2) {
                    if (wVar != null) {
                        d9.g.a(wVar, th2);
                    } else {
                        wVar = new w("Exception in completion handler " + lVarF + " for " + this, th2);
                    }
                }
            }
        }
        if (wVar != null) {
            I(wVar);
        }
        x(th);
    }

    public void S(Object obj) {
    }

    public void T() {
    }

    public final void U(u0 u0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        s1 s1Var = new s1();
        Object c1Var = s1Var;
        if (!u0Var.f1967j) {
            c1Var = new c1(s1Var);
        }
        do {
            atomicReferenceFieldUpdater = f1955j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, u0Var, c1Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == u0Var);
    }

    public final void V(m1 m1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        s1 s1Var = new s1();
        m1Var.getClass();
        ja.l.k.set(s1Var, m1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = ja.l.f2431j;
        atomicReferenceFieldUpdater2.set(s1Var, m1Var);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(m1Var) == m1Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(m1Var, m1Var, s1Var)) {
                    if (atomicReferenceFieldUpdater2.get(m1Var) != m1Var) {
                        break;
                    }
                }
                s1Var.e(m1Var);
                break loop0;
            }
            break;
        }
        ja.l lVarF = m1Var.f();
        do {
            atomicReferenceFieldUpdater = f1955j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, m1Var, lVarF)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == m1Var);
    }

    public final int W(Object obj) {
        boolean z10 = obj instanceof u0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1955j;
        if (z10) {
            if (((u0) obj).f1967j) {
                return 0;
            }
            u0 u0Var = p1.g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, u0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            T();
            return 1;
        }
        if (!(obj instanceof c1)) {
            return 0;
        }
        s1 s1Var = ((c1) obj).f1933j;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, s1Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        T();
        return 1;
    }

    public final Object Y(Object obj, Object obj2) {
        if (!(obj instanceof d1)) {
            return p1.f1962a;
        }
        if (((obj instanceof u0) || (obj instanceof m1)) && !(obj instanceof p) && !(obj2 instanceof v)) {
            d1 d1Var = (d1) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1955j;
            ja.x xVar = p1.f1962a;
            Object e1Var = obj2 instanceof d1 ? new e1((d1) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, d1Var, e1Var)) {
                if (atomicReferenceFieldUpdater.get(this) != d1Var) {
                    return p1.c;
                }
            }
            S(obj2);
            A(d1Var, obj2);
            return obj2;
        }
        d1 d1Var2 = (d1) obj;
        s1 s1VarG = G(d1Var2);
        if (s1VarG == null) {
            return p1.c;
        }
        c cVar = d1Var2 instanceof c ? (c) d1Var2 : null;
        if (cVar == null) {
            cVar = new c(s1VarG, false, null);
        }
        kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0();
        synchronized (cVar) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c.k;
            if (atomicIntegerFieldUpdater.get(cVar) != 0) {
                return p1.f1962a;
            }
            atomicIntegerFieldUpdater.set(cVar, 1);
            if (cVar != d1Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1955j;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, d1Var2, cVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != d1Var2) {
                        return p1.c;
                    }
                }
            }
            boolean zD = cVar.d();
            v vVar = obj2 instanceof v ? (v) obj2 : null;
            if (vVar != null) {
                cVar.a(vVar.f1969a);
            }
            Throwable thC = zD ? null : cVar.c();
            l0Var.f2480j = thC;
            if (thC != null) {
                R(s1VarG, thC);
            }
            p pVarQ = Q(s1VarG);
            if (pVarQ != null && Z(cVar, pVarQ, obj2)) {
                return p1.b;
            }
            s1VarG.c(new ja.i(2), 2);
            p pVarQ2 = Q(s1VarG);
            return (pVarQ2 == null || !Z(cVar, pVarQ2, obj2)) ? C(cVar, obj2) : p1.b;
        }
    }

    public final boolean Z(c cVar, p pVar, Object obj) {
        while (f0.G(pVar.n, false, new b(this, cVar, pVar, obj)) == u1.f1968j) {
            pVar = Q(pVar);
            if (pVar == null) {
                return false;
            }
        }
        return true;
    }

    public Object a() throws Throwable {
        Object obj = f1955j.get(this);
        if (obj instanceof d1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof v) {
            throw ((v) obj).f1969a;
        }
        return p1.a(obj);
    }

    @Override // ea.i1
    public final o b(n1 n1Var) {
        p pVar = new p(n1Var);
        pVar.m = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1955j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof u0) {
                u0 u0Var = (u0) obj;
                if (u0Var.f1967j) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, pVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                U(u0Var);
            } else {
                boolean z10 = obj instanceof d1;
                u1 u1Var = u1.f1968j;
                if (!z10) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    v vVar = obj2 instanceof v ? (v) obj2 : null;
                    pVar.j(vVar != null ? vVar.f1969a : null);
                    return u1Var;
                }
                s1 s1VarB = ((d1) obj).b();
                if (s1VarB == null) {
                    V((m1) obj);
                } else if (!s1VarB.c(pVar, 7)) {
                    boolean zC = s1VarB.c(pVar, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof c) {
                        thC = ((c) obj3).c();
                    } else {
                        v vVar2 = obj3 instanceof v ? (v) obj3 : null;
                        if (vVar2 != null) {
                            thC = vVar2.f1969a;
                        }
                    }
                    pVar.j(thC);
                    if (zC) {
                        break loop0;
                    }
                    return u1Var;
                }
            }
        }
        return pVar;
    }

    @Override // ea.i1
    public final r0 c(s9.c cVar) {
        return K(true, new g1(cVar));
    }

    @Override // ea.i1
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new j1(y(), null, this);
        }
        w(cancellationException);
    }

    @Override // ea.i1
    public final CancellationException d() {
        CancellationException cancellationException;
        Object obj = f1955j.get(this);
        if (!(obj instanceof c)) {
            if (obj instanceof d1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof v)) {
                return new j1(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((v) obj).f1969a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new j1(y(), th, this) : cancellationException;
        }
        Throwable thC = ((c) obj).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = y();
        }
        return new j1(strConcat, thC, this);
    }

    @Override // i9.j
    public final Object fold(Object obj, s9.e eVar) {
        return com.bumptech.glide.d.G(this, obj, eVar);
    }

    @Override // i9.j
    public final i9.h get(i9.i iVar) {
        return com.bumptech.glide.d.I(this, iVar);
    }

    @Override // i9.h
    public final i9.i getKey() {
        return h1.f1945j;
    }

    @Override // ea.i1
    public final r0 i(boolean z10, boolean z11, l1 l1Var) {
        return K(z11, z10 ? new f1(l1Var) : new g1(l1Var));
    }

    @Override // ea.i1
    public boolean isActive() {
        Object obj = f1955j.get(this);
        return (obj instanceof d1) && ((d1) obj).isActive();
    }

    @Override // ea.i1
    public final boolean isCancelled() {
        Object obj = f1955j.get(this);
        if (obj instanceof v) {
            return true;
        }
        return (obj instanceof c) && ((c) obj).d();
    }

    @Override // ea.i1
    public final Object j(i9.e eVar) {
        Object obj;
        d9.r0 r0Var;
        do {
            obj = f1955j.get(this);
            boolean z10 = obj instanceof d1;
            r0Var = d9.r0.f1833a;
            if (!z10) {
                f0.s(eVar.getContext());
                return r0Var;
            }
        } while (W(obj) < 0);
        k kVar = new k(j9.f.b(eVar), 1);
        kVar.u();
        kVar.w(new s0(f0.G(this, true, new y1(kVar))));
        Object objT = kVar.t();
        j9.a aVar = j9.a.f2417j;
        if (objT != aVar) {
            objT = r0Var;
        }
        return objT == aVar ? objT : r0Var;
    }

    @Override // i9.j
    public final i9.j minusKey(i9.i iVar) {
        return com.bumptech.glide.d.c0(this, iVar);
    }

    @Override // i9.j
    public final i9.j plus(i9.j jVar) {
        return com.bumptech.glide.d.e0(jVar, this);
    }

    @Override // ea.i1
    public final boolean start() {
        int iW;
        do {
            iW = W(f1955j.get(this));
            if (iW == 0) {
                return false;
            }
        } while (iW != 1);
        return true;
    }

    public void t(Object obj) {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(P() + '{' + X(f1955j.get(this)) + '}');
        sb.append('@');
        sb.append(f0.w(this));
        return sb.toString();
    }

    public void u(Object obj) {
        t(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0065, code lost:
    
        r0 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040 A[PHI: r0
  0x0040: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v16 java.lang.Object) binds: [B:3:0x000a, B:16:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.n1.v(java.lang.Object):boolean");
    }

    public void w(CancellationException cancellationException) {
        v(cancellationException);
    }

    public final boolean x(Throwable th) {
        if (M()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        o oVar = (o) k.get(this);
        return (oVar == null || oVar == u1.f1968j) ? z10 : oVar.a(th) || z10;
    }

    public String y() {
        return "Job was cancelled";
    }

    public boolean z(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return v(th) && E();
    }
}
