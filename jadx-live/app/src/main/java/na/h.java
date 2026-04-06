package na;

import i9.j;
import ja.v;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends v {
    public final /* synthetic */ AtomicReferenceArray n;

    public h(long j10, h hVar, int i10) {
        super(j10, hVar, i10);
        this.n = new AtomicReferenceArray(g.f);
    }

    @Override // ja.v
    public final int g() {
        return g.f;
    }

    @Override // ja.v
    public final void h(j jVar, int i10) {
        this.n.set(i10, g.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.l + ", hashCode=" + hashCode() + ']';
    }
}
