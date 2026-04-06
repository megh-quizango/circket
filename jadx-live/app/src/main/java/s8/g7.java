package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g7 extends h7 {
    @Override // s8.h7
    public final void a() {
        this.f3349j.onComplete();
    }

    @Override // s8.h7
    public final void b() {
        Object andSet = getAndSet(null);
        if (andSet != null) {
            this.f3349j.onNext(andSet);
        }
    }
}
