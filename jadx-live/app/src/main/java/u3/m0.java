package u3;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends d0 {
    public final Callable l;
    public final /* synthetic */ n0 m;

    public m0(n0 n0Var, Callable callable) {
        this.m = n0Var;
        callable.getClass();
        this.l = callable;
    }

    @Override // u3.d0
    public final void a(Throwable th) {
        this.m.m(th);
    }

    @Override // u3.d0
    public final void b(Object obj) {
        this.m.l(obj);
    }

    @Override // u3.d0
    public final boolean d() {
        return this.m.isDone();
    }

    @Override // u3.d0
    public final Object e() {
        return this.l.call();
    }

    @Override // u3.d0
    public final String f() {
        return this.l.toString();
    }
}
