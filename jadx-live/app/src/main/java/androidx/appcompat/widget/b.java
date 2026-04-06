package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f210j;
    public final /* synthetic */ Toolbar k;

    public /* synthetic */ b(Toolbar toolbar, int i10) {
        this.f210j = i10;
        this.k = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f210j) {
            case 0:
                this.k.collapseActionView();
                break;
            default:
                this.k.invalidateMenu();
                break;
        }
    }
}
