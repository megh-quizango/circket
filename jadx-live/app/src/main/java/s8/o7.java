package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o7 implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3424j = 0;
    public final u8.d k;
    public final int l;
    public volatile boolean m;
    public Throwable n;
    public final AtomicInteger o;

    public o7(n7 n7Var, int i10, int i11) {
        this.o = n7Var;
        this.l = i10;
        this.k = new u8.d(i11);
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3424j) {
            case 0:
                this.m = true;
                ((n7) this.o).a();
                break;
            default:
                this.m = true;
                ((n7) this.o).a();
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3424j) {
            case 0:
                this.n = th;
                this.m = true;
                ((n7) this.o).a();
                break;
            default:
                this.n = th;
                this.m = true;
                ((n7) this.o).a();
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3424j) {
            case 0:
                this.k.offer(obj);
                ((n7) this.o).a();
                break;
            default:
                this.k.offer(obj);
                ((n7) this.o).a();
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3424j) {
            case 0:
                n7 n7Var = (n7) this.o;
                n7Var.l.a(this.l, bVar);
                break;
            default:
                n7 n7Var2 = (n7) this.o;
                n7Var2.l.a(this.l, bVar);
                break;
        }
    }

    public o7(n7 n7Var, int i10, int i11, byte b) {
        this.o = n7Var;
        this.l = i10;
        this.k = new u8.d(i11);
    }
}
