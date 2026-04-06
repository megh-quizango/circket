package ja;

import ea.d2;
import ea.f0;
import ea.n0;
import ea.v0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends n0 implements k9.d, i9.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2427q = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final ea.y m;
    public final i9.e n;
    public Object o;
    public final Object p;

    public f(ea.y yVar, i9.e<Object> eVar) {
        super(-1);
        this.m = yVar;
        this.n = eVar;
        this.o = g.f2428a;
        this.p = z.b(eVar.getContext());
    }

    @Override // ea.n0
    public final i9.e c() {
        return this;
    }

    @Override // k9.d
    public final k9.d getCallerFrame() {
        i9.e eVar = this.n;
        if (eVar instanceof k9.d) {
            return (k9.d) eVar;
        }
        return null;
    }

    @Override // i9.e
    public final i9.j getContext() {
        return this.n.getContext();
    }

    @Override // ea.n0
    public final Object h() {
        Object obj = this.o;
        this.o = g.f2428a;
        return obj;
    }

    @Override // i9.e
    public final void resumeWith(Object obj) {
        Throwable thA = d9.u.a(obj);
        Object vVar = thA == null ? obj : new ea.v(thA, false, 2, null);
        i9.e eVar = this.n;
        i9.j context = eVar.getContext();
        ea.y yVar = this.m;
        if (yVar.isDispatchNeeded(context)) {
            this.o = vVar;
            this.l = 0;
            yVar.dispatch(eVar.getContext(), this);
            return;
        }
        v0 v0VarA = d2.a();
        if (v0VarA.f1970j >= 4294967296L) {
            this.o = vVar;
            this.l = 0;
            v0VarA.h(this);
            return;
        }
        v0VarA.k(true);
        try {
            i9.j context2 = eVar.getContext();
            Object objC = z.c(context2, this.p);
            try {
                eVar.resumeWith(obj);
                while (v0VarA.m()) {
                }
            } finally {
                z.a(context2, objC);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.m + ", " + f0.c0(this.n) + ']';
    }
}
