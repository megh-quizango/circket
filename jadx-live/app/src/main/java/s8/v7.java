package s8;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v7 extends ArrayDeque implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3504j;
    public final int k;
    public i8.b l;

    public v7(g8.r rVar, int i10) {
        super(i10);
        this.f3504j = rVar;
        this.k = i10;
    }

    @Override // i8.b
    public final void dispose() {
        this.l.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        this.f3504j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3504j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.k == size()) {
            this.f3504j.onNext(poll());
        }
        offer(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.l, bVar)) {
            this.l = bVar;
            this.f3504j.onSubscribe(this);
        }
    }
}
