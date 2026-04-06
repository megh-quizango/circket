package androidx.compose.ui.platform;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f426j;
    public final /* synthetic */ Object k;

    public /* synthetic */ d(Object obj, int i10) {
        this.f426j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f426j) {
            case 0:
                AndroidComposeView.sendHoverExitEvent$lambda$10((AndroidComposeView) this.k);
                break;
            default:
                AndroidComposeViewAccessibilityDelegateCompat.semanticsChangeChecker$lambda$50((AndroidComposeViewAccessibilityDelegateCompat) this.k);
                break;
        }
    }
}
