package androidx.media3.ui;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f758j;
    public final /* synthetic */ PlayerControlViewLayoutManager k;

    public /* synthetic */ f(PlayerControlViewLayoutManager playerControlViewLayoutManager, int i10) {
        this.f758j = i10;
        this.k = playerControlViewLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f758j) {
            case 0:
                this.k.updateLayoutForSizeChange();
                break;
            case 1:
                this.k.onLayoutWidthChanged();
                break;
            case 2:
                this.k.showAllBars();
                break;
            case 3:
                this.k.hideAllBars();
                break;
            case 4:
                this.k.hideProgressBar();
                break;
            case 5:
                this.k.hideMainBar();
                break;
            default:
                this.k.hideController();
                break;
        }
    }
}
