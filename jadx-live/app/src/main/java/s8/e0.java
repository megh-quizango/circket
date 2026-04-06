package s8;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends z8.c {
    public final /* synthetic */ int k;
    public final o8.p l;

    public /* synthetic */ e0(o8.p pVar, int i10) {
        this.k = i10;
        this.l = pVar;
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.k) {
            case 0:
                ((c0) this.l).onComplete();
                break;
            default:
                ((w9) this.l).onComplete();
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.k) {
            case 0:
                ((c0) this.l).onError(th);
                break;
            default:
                w9 w9Var = (w9) this.l;
                w9Var.f3540t.dispose();
                w9Var.f3539s.dispose();
                w9Var.onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.k) {
            case 0:
                c0 c0Var = (c0) this.l;
                c0Var.getClass();
                try {
                    Object objCall = c0Var.f3257q.call();
                    m8.i.b(objCall, "The buffer supplied is null");
                    Collection collection = (Collection) objCall;
                    synchronized (c0Var) {
                        try {
                            Object obj2 = c0Var.f3259s;
                            if (obj2 != null) {
                                c0Var.f3259s = collection;
                                c0Var.o0(obj2, c0Var);
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    ea.f0.b0(th);
                    c0Var.dispose();
                    c0Var.k.onError(th);
                    return;
                }
            default:
                w9 w9Var = (w9) this.l;
                w9Var.l.offer(new x9(null, obj));
                if (w9Var.m0()) {
                    w9Var.q0();
                    return;
                }
                return;
        }
    }
}
