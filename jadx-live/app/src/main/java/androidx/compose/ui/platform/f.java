package androidx.compose.ui.platform;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f427j;
    public final /* synthetic */ s9.a k;

    public /* synthetic */ f(int i10, s9.a aVar) {
        this.f427j = i10;
        this.k = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f427j) {
            case 0:
                this.k.invoke();
                break;
            default:
                AndroidComposeView.schedule$lambda$38(this.k);
                break;
        }
    }
}
