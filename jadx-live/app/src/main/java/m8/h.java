package m8;

import g8.l;
import g8.p;
import java.util.List;
import java.util.Map;
import k8.n;
import s8.j8;
import s8.n3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements k8.b, n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2646j;
    public final n k;

    public /* synthetic */ h(n nVar, int i10) {
        this.f2646j = i10;
        this.k = nVar;
    }

    @Override // k8.b
    public void accept(Object obj, Object obj2) {
        ((Map) obj).put(this.k.apply(obj2), obj2);
    }

    @Override // k8.n
    public Object apply(Object obj) {
        switch (this.f2646j) {
            case 1:
                Object objApply = this.k.apply(obj);
                i.b(objApply, "The mapper returned a null Iterable");
                return new n3((Iterable) objApply);
            case 2:
                Object objApply2 = this.k.apply(obj);
                i.b(objApply2, "The itemDelay returned a null ObservableSource");
                return new j8((p) objApply2, 1L).map(new h0.a(obj, 1)).defaultIfEmpty(obj);
            default:
                return l.zipIterable((List) obj, this.k, false, l.bufferSize());
        }
    }
}
