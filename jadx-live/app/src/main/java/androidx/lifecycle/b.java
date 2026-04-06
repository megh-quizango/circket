package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f520j;
    public final /* synthetic */ Object k;

    public /* synthetic */ b(Object obj, int i10) {
        this.f520j = i10;
        this.k = obj;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f520j) {
            case 0:
                return CoroutineLiveData._init_$lambda$0((CoroutineLiveData) this.k);
            default:
                return SavedStateHandleSupport.getSavedStateHandlesVM((ViewModelStoreOwner) this.k);
        }
    }
}
