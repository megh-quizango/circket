package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ScrolledOffset {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f249a;
    public final /* synthetic */ TopAppBarScrollBehavior b;

    public /* synthetic */ a(TopAppBarScrollBehavior topAppBarScrollBehavior, int i10) {
        this.f249a = i10;
        this.b = topAppBarScrollBehavior;
    }

    @Override // androidx.compose.material3.ScrolledOffset
    public final float offset() {
        switch (this.f249a) {
            case 0:
                return AppBarKt$SingleRowTopAppBar$3.invoke$lambda$1$lambda$0(this.b);
            default:
                return AppBarKt$TwoRowsTopAppBar$6.invoke$lambda$3$lambda$2$lambda$1(this.b);
        }
    }
}
