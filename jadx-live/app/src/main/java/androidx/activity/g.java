package androidx.activity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f189j;
    public final /* synthetic */ ComponentActivity k;

    public /* synthetic */ g(ComponentActivity componentActivity, int i10) {
        this.f189j = i10;
        this.k = componentActivity;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f189j) {
            case 0:
                return ComponentActivity.fullyDrawnReporter_delegate$lambda$0$0(this.k);
            case 1:
                return ComponentActivity.fullyDrawnReporter_delegate$lambda$0(this.k);
            case 2:
                return ComponentActivity.onBackPressedInput_delegate$lambda$0(this.k);
            case 3:
                return ComponentActivity.defaultViewModelProviderFactory_delegate$lambda$0(this.k);
            default:
                return ComponentActivity.onBackPressedDispatcher_delegate$lambda$0(this.k);
        }
    }
}
