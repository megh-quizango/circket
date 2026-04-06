package androidx.compose.runtime.saveable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f383j;

    public /* synthetic */ i(int i10) {
        this.f383j = i10;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f383j) {
            case 0:
                return SaveableStateHolderKt.rememberSaveableStateHolder$lambda$1$lambda$0();
            default:
                return SaveableStateRegistryKt.LocalSaveableStateRegistry$lambda$0();
        }
    }
}
