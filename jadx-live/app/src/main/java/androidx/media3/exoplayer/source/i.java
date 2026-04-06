package androidx.media3.exoplayer.source;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f690j;
    public final /* synthetic */ ProgressiveMediaPeriod k;

    public /* synthetic */ i(ProgressiveMediaPeriod progressiveMediaPeriod, int i10) {
        this.f690j = i10;
        this.k = progressiveMediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f690j) {
            case 0:
                this.k.lambda$onLengthKnown$2();
                break;
            case 1:
                this.k.maybeFinishPrepare();
                break;
            default:
                this.k.lambda$new$0();
                break;
        }
    }
}
