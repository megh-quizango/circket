package androidx.compose.runtime.saveable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f377j;
    public final /* synthetic */ Object k;

    public /* synthetic */ c(Object obj, int i10) {
        this.f377j = i10;
        this.k = obj;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f377j) {
            case 0:
                return SaveableHolder.valueProvider$lambda$2((SaveableHolder) this.k);
            default:
                return SaveableStateRegistryWrapper._init_$lambda$1((SaveableStateRegistryWrapper) this.k);
        }
    }
}
