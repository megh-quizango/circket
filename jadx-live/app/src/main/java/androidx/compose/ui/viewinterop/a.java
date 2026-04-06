package androidx.compose.ui.viewinterop;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f449j;
    public final /* synthetic */ s9.a k;

    public /* synthetic */ a(int i10, s9.a aVar) {
        this.f449j = i10;
        this.k = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f449j) {
            case 0:
                this.k.invoke();
                break;
            default:
                this.k.invoke();
                break;
        }
    }
}
