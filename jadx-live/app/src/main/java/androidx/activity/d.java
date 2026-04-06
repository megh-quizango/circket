package androidx.activity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f186j;
    public final /* synthetic */ ComponentActivity k;

    public /* synthetic */ d(ComponentActivity componentActivity, int i10) {
        this.f186j = i10;
        this.k = componentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f186j) {
            case 0:
                ComponentActivity.onBackPressedDispatcher_delegate$lambda$0$0(this.k);
                break;
            default:
                this.k.invalidateMenu();
                break;
        }
    }
}
