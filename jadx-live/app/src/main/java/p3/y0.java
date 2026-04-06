package p3;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends c3 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c3 f2871j;
    public Object k = null;
    public c3 l = m1.m;

    public y0(u0 u0Var) {
        this.f2871j = u0Var.n.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.l.hasNext() || this.f2871j.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.l.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f2871j.next();
            this.k = entry.getKey();
            this.l = ((n0) entry.getValue()).iterator();
        }
        Object obj = this.k;
        Objects.requireNonNull(obj);
        return new o0(obj, this.l.next());
    }
}
