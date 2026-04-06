package s8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Iterable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.p f3256j;
    public final int k;

    public c(g8.p pVar, int i10) {
        this.f3256j = pVar;
        this.k = i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.k);
        this.f3256j.subscribe(bVar);
        return bVar;
    }
}
