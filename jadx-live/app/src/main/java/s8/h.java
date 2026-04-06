package s8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Iterable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.p f3338j;
    public final Object k;

    public h(g8.p pVar, Object obj) {
        this.f3338j = pVar;
        this.k = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Object obj = this.k;
        g gVar = new g();
        gVar.k = obj;
        this.f3338j.subscribe(gVar);
        return new f(gVar);
    }
}
