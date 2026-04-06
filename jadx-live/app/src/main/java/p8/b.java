package p8;

import g8.r;
import java.util.concurrent.atomic.AtomicReference;
import s8.p5;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements r, za.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2887j;
    public final Object k;
    public Object l;

    public /* synthetic */ b(r rVar, AtomicReference atomicReference, int i10) {
        this.f2887j = i10;
        this.k = rVar;
        this.l = atomicReference;
    }

    @Override // za.b
    public void cancel() {
        ((i8.b) this.l).dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f2887j) {
            case 0:
                ((g8.g) this.k).onComplete();
                break;
            case 1:
                ((c9.b) this.k).onComplete();
                break;
            default:
                ((r) this.k).onComplete();
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f2887j) {
            case 0:
                ((g8.g) this.k).onError(th);
                break;
            case 1:
                ((c9.b) this.k).onError(th);
                break;
            default:
                ((r) this.k).onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f2887j) {
            case 0:
                ((g8.g) this.k).onNext(obj);
                break;
            case 1:
                ((c9.b) this.k).onNext(obj);
                break;
            default:
                ((r) this.k).onNext(obj);
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f2887j) {
            case 0:
                this.l = bVar;
                ((g8.g) this.k).a(this);
                break;
            case 1:
                l8.c.e((p5) this.l, bVar);
                break;
            default:
                l8.c.c((AtomicReference) this.l, bVar);
                break;
        }
    }

    @Override // za.b
    public void request(long j10) {
    }

    public b(g8.g gVar) {
        this.f2887j = 0;
        this.k = gVar;
    }
}
