package m8;

import k8.n;
import k8.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements n, o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Class f2640j;

    @Override // k8.n
    public Object apply(Object obj) {
        return this.f2640j.cast(obj);
    }

    @Override // k8.o
    public boolean test(Object obj) {
        return this.f2640j.isInstance(obj);
    }
}
