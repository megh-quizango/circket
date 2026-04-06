package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g4 implements k8.a, k8.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3330j;
    public final g8.r k;

    public /* synthetic */ g4(g8.r rVar, int i10) {
        this.f3330j = i10;
        this.k = rVar;
    }

    @Override // k8.f
    public void accept(Object obj) {
        switch (this.f3330j) {
            case 1:
                this.k.onError((Throwable) obj);
                break;
            default:
                this.k.onNext(obj);
                break;
        }
    }

    @Override // k8.a
    public void run() {
        this.k.onComplete();
    }
}
