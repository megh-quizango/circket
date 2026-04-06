package p3;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends c3 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2833j;
    public Object k;
    public final /* synthetic */ Iterator l;

    public d1(c3 c3Var) {
        this.l = c3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2833j > 0 || this.l.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2833j <= 0) {
            f2 f2Var = (f2) this.l.next();
            this.k = f2Var.f2839a;
            this.f2833j = f2Var.a();
        }
        this.f2833j--;
        Object obj = this.k;
        Objects.requireNonNull(obj);
        return obj;
    }
}
