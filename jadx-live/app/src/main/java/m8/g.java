package m8;

import g8.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements k8.a, k8.f, k8.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2645j;
    public final k8.f k;

    public /* synthetic */ g(k8.f fVar, int i10) {
        this.f2645j = i10;
        this.k = fVar;
    }

    @Override // k8.f
    public void accept(Object obj) {
        switch (this.f2645j) {
            case 1:
                Throwable th = (Throwable) obj;
                i.b(th, "error is null");
                this.k.accept(new k(new x8.k(th)));
                break;
            default:
                i.b(obj, "value is null");
                this.k.accept(new k(obj));
                break;
        }
    }

    @Override // k8.c
    public Object apply(Object obj, Object obj2) {
        this.k.accept((g8.e) obj2);
        return obj;
    }

    @Override // k8.a
    public void run() {
        this.k.accept(k.b);
    }
}
