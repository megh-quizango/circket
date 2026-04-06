package ea;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n0 extends la.i {
    public int l;

    public n0(int i10) {
        this.l = i10;
    }

    public void a(CancellationException cancellationException) {
    }

    public abstract i9.e c();

    public Throwable d(Object obj) {
        v vVar = obj instanceof v ? (v) obj : null;
        if (vVar != null) {
            return vVar.f1969a;
        }
        return null;
    }

    public Object e(Object obj) {
        return obj;
    }

    public final void f(Throwable th) {
        f0.F(c().getContext(), new e0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            i9.e eVarC = c();
            kotlin.jvm.internal.s.e(eVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            ja.f fVar = (ja.f) eVarC;
            i9.e eVar = fVar.n;
            Object obj = fVar.p;
            i9.j context = eVar.getContext();
            Object objC = ja.z.c(context, obj);
            i1 i1Var = null;
            j2 j2VarC = objC != ja.z.f2442a ? x.c(eVar, context, objC) : null;
            try {
                i9.j context2 = eVar.getContext();
                Object objH = h();
                Throwable thD = d(objH);
                if (thD == null) {
                    int i10 = this.l;
                    boolean z10 = true;
                    if (i10 != 1 && i10 != 2) {
                        z10 = false;
                    }
                    if (z10) {
                        i1Var = (i1) context2.get(h1.f1945j);
                    }
                }
                if (i1Var != null && !i1Var.isActive()) {
                    CancellationException cancellationExceptionD = i1Var.d();
                    a(cancellationExceptionD);
                    int i11 = d9.u.f1836j;
                    eVar.resumeWith(com.bumptech.glide.d.D(cancellationExceptionD));
                } else if (thD != null) {
                    int i12 = d9.u.f1836j;
                    eVar.resumeWith(com.bumptech.glide.d.D(thD));
                } else {
                    int i13 = d9.u.f1836j;
                    eVar.resumeWith(e(objH));
                }
                if (j2VarC != null && !j2VarC.d0()) {
                    return;
                }
                ja.z.a(context, objC);
            } catch (Throwable th) {
                if (j2VarC == null || j2VarC.d0()) {
                    ja.z.a(context, objC);
                }
                throw th;
            }
        } catch (Throwable th2) {
            f(th2);
        }
    }
}
