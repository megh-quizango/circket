package s8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements Iterable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.p f3367j;

    public k(g8.p pVar) {
        this.f3367j = pVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new i(this.f3367j, new j());
    }
}
