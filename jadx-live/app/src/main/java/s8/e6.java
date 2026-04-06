package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e6 extends AtomicReference implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3301j;
    public final /* synthetic */ AtomicInteger k;

    public /* synthetic */ e6(AtomicInteger atomicInteger, int i10) {
        this.f3301j = i10;
        this.k = atomicInteger;
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3301j) {
            case 0:
                f6 f6Var = (f6) this.k;
                l8.c.a(f6Var.o);
                p9.a.B(f6Var.k, f6Var, f6Var.m);
                break;
            case 1:
                f6 f6Var2 = (f6) this.k;
                l8.c.a(f6Var2.o);
                p9.a.B(f6Var2.k, f6Var2, f6Var2.m);
                break;
            default:
                p8 p8Var = (p8) this.k;
                l8.c.a(p8Var.k);
                p9.a.B(p8Var.f3435j, p8Var, p8Var.m);
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3301j) {
            case 0:
                f6 f6Var = (f6) this.k;
                l8.c.a(f6Var.o);
                p9.a.C(f6Var.k, th, f6Var, f6Var.m);
                break;
            case 1:
                f6 f6Var2 = (f6) this.k;
                l8.c.a(f6Var2.o);
                p9.a.C(f6Var2.k, th, f6Var2, f6Var2.m);
                break;
            default:
                p8 p8Var = (p8) this.k;
                l8.c.a(p8Var.k);
                p9.a.C(p8Var.f3435j, th, p8Var, p8Var.m);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3301j) {
            case 0:
                ((f6) this.k).a();
                break;
            case 1:
                ((f6) this.k).a();
                break;
            default:
                l8.c.a(this);
                p8 p8Var = (p8) this.k;
                l8.c.a(p8Var.k);
                p9.a.B(p8Var.f3435j, p8Var, p8Var.m);
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3301j) {
            case 0:
                l8.c.e(this, bVar);
                break;
            case 1:
                l8.c.e(this, bVar);
                break;
            default:
                l8.c.e(this, bVar);
                break;
        }
    }
}
