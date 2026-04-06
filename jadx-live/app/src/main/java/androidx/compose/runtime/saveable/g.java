package androidx.compose.runtime.saveable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f381j;

    public /* synthetic */ g(int i10) {
        this.f381j = i10;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        SaverScope saverScope = (SaverScope) obj;
        switch (this.f381j) {
            case 0:
                return SaveableStateHolderImpl.Saver$lambda$11(saverScope, (SaveableStateHolderImpl) obj2);
            default:
                return SaverKt.AutoSaver$lambda$0(saverScope, obj2);
        }
    }
}
