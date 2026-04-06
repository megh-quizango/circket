package androidx.work.impl.background.systemalarm;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f800j;
    public final /* synthetic */ DelayMetCommandHandler k;

    public /* synthetic */ a(DelayMetCommandHandler delayMetCommandHandler, int i10) {
        this.f800j = i10;
        this.k = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f800j) {
            case 0:
                this.k.stopWork();
                break;
            default:
                this.k.startWork();
                break;
        }
    }
}
