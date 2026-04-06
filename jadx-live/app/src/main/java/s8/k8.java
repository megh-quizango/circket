package s8;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k8 extends ArrayDeque implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3380j;
    public final int k;
    public i8.b l;
    public volatile boolean m;

    public k8(g8.r rVar, int i10) {
        this.f3380j = rVar;
        this.k = i10;
    }

    @Override // i8.b
    public final void dispose() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.l.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        g8.r rVar = this.f3380j;
        while (!this.m) {
            Object objPoll = poll();
            if (objPoll == null) {
                if (this.m) {
                    return;
                }
                rVar.onComplete();
                return;
            }
            rVar.onNext(objPoll);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3380j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.k == size()) {
            poll();
        }
        offer(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.l, bVar)) {
            this.l = bVar;
            this.f3380j.onSubscribe(this);
        }
    }
}
