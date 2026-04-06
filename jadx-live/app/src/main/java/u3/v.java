package u3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends d0 {
    public final x l = x.f3788j;
    public final /* synthetic */ w m;
    public final h0.a n;
    public final /* synthetic */ w o;

    public v(w wVar, h0.a aVar) {
        this.o = wVar;
        this.m = wVar;
        this.n = aVar;
    }

    @Override // u3.d0
    public final void a(Throwable th) {
        w wVar = this.m;
        wVar.f3787v = null;
        if (th instanceof ExecutionException) {
            wVar.m(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            wVar.cancel(false);
        } else {
            wVar.m(th);
        }
    }

    @Override // u3.d0
    public final void b(Object obj) {
        this.m.f3787v = null;
        this.o.l(obj);
    }

    @Override // u3.d0
    public final boolean d() {
        return this.m.isDone();
    }

    @Override // u3.d0
    public final Object e() {
        this.n.call();
        return null;
    }

    @Override // u3.d0
    public final String f() {
        return this.n.toString();
    }
}
