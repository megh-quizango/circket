package ia;

import d9.r0;
import ja.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y implements ha.k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i9.j f2358j;
    public final Object k;
    public final e l;

    public y(ha.k kVar, i9.j jVar) {
        this.f2358j = jVar;
        this.k = z.b(jVar);
        this.l = new e(kVar, null, 2);
    }

    @Override // ha.k
    public final Object emit(Object obj, i9.e eVar) {
        Object objB = c.b(this.f2358j, obj, this.k, this.l, eVar);
        return objB == j9.a.f2417j ? objB : r0.f1833a;
    }
}
