package retrofit2;

import retrofit2.DefaultCallAdapterFactory;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3138j;
    public final /* synthetic */ DefaultCallAdapterFactory.ExecutorCallbackCall.AnonymousClass1 k;
    public final /* synthetic */ Callback l;
    public final /* synthetic */ Object m;

    public /* synthetic */ a(DefaultCallAdapterFactory.ExecutorCallbackCall.AnonymousClass1 anonymousClass1, Callback callback, Object obj, int i10) {
        this.f3138j = i10;
        this.k = anonymousClass1;
        this.l = callback;
        this.m = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3138j) {
            case 0:
                this.k.lambda$onResponse$0(this.l, (Response) this.m);
                break;
            default:
                this.k.lambda$onFailure$1(this.l, (Throwable) this.m);
                break;
        }
    }
}
