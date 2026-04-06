package androidx.media3.common.util;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f561j;
    public final /* synthetic */ BackgroundThreadStateHandler k;
    public final /* synthetic */ Object l;

    public /* synthetic */ a(BackgroundThreadStateHandler backgroundThreadStateHandler, Object obj, int i10) {
        this.f561j = i10;
        this.k = backgroundThreadStateHandler;
        this.l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f561j) {
            case 0:
                this.k.lambda$setStateInBackground$2(this.l);
                break;
            default:
                this.k.lambda$updateStateAsync$0(this.l);
                break;
        }
    }
}
