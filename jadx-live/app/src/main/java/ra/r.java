package ra;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements Iterable, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p f3131j;

    public r(p pVar) {
        this.f3131j = pVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new aa.b(this.f3131j);
    }
}
