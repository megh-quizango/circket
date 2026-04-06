package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f253j;
    public final /* synthetic */ Object k;

    public /* synthetic */ b(Object obj, int i10) {
        this.f253j = i10;
        this.k = obj;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f253j) {
            case 0:
                return ((ComposerImpl) this.k).currentStackTrace();
            case 1:
                return ((ComposerImpl) this.k).currentStackTrace();
            default:
                return Recomposer.broadcastFrameClock$lambda$2((Recomposer) this.k);
        }
    }
}
