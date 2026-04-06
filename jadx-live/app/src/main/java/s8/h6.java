package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h6 extends AtomicReference implements n6 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l6 f3348j;
    public int k;

    public h6() {
        l6 l6Var = new l6(null);
        this.f3348j = l6Var;
        set(l6Var);
    }

    @Override // s8.n6
    public final void a(j6 j6Var) {
        if (j6Var.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        do {
            l6 l6VarE = (l6) j6Var.l;
            if (l6VarE == null) {
                l6VarE = e();
                j6Var.l = l6VarE;
            }
            while (!j6Var.m) {
                l6 l6Var = (l6) l6VarE.get();
                if (l6Var != null) {
                    Object objF = f(l6Var.f3387j);
                    g8.r rVar = j6Var.k;
                    if (objF == x8.l.f3995j) {
                        rVar.onComplete();
                    } else if (objF instanceof x8.k) {
                        rVar.onError(((x8.k) objF).f3994j);
                    } else {
                        rVar.onNext(objF);
                        l6VarE = l6Var;
                    }
                    j6Var.l = null;
                    return;
                }
                j6Var.l = l6VarE;
                iAddAndGet = j6Var.addAndGet(-iAddAndGet);
            }
            j6Var.l = null;
            return;
        } while (iAddAndGet != 0);
    }

    @Override // s8.n6
    public final void b(Throwable th) {
        l6 l6Var = new l6(d(new x8.k(th)));
        this.f3348j.set(l6Var);
        this.f3348j = l6Var;
        this.k++;
        h();
    }

    @Override // s8.n6
    public final void c(Object obj) {
        l6 l6Var = new l6(d(obj));
        this.f3348j.set(l6Var);
        this.f3348j = l6Var;
        this.k++;
        g();
    }

    @Override // s8.n6
    public final void complete() {
        l6 l6Var = new l6(d(x8.l.f3995j));
        this.f3348j.set(l6Var);
        this.f3348j = l6Var;
        this.k++;
        h();
    }

    public Object d(Object obj) {
        return obj;
    }

    public l6 e() {
        return (l6) get();
    }

    public Object f(Object obj) {
        return obj;
    }

    public abstract void g();

    public void h() {
        l6 l6Var = (l6) get();
        if (l6Var.f3387j != null) {
            l6 l6Var2 = new l6(null);
            l6Var2.lazySet(l6Var.get());
            set(l6Var2);
        }
    }
}
