package s8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m3 extends o8.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3392j;
    public final Iterator k;
    public volatile boolean l;
    public boolean m;
    public boolean n;
    public boolean o;

    public m3(g8.r rVar, Iterator it) {
        this.f3392j = rVar;
        this.k = it;
    }

    @Override // n8.c
    public final int b(int i10) {
        this.m = true;
        return 1;
    }

    @Override // n8.f
    public final void clear() {
        this.n = true;
    }

    @Override // i8.b
    public final void dispose() {
        this.l = true;
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return this.n;
    }

    @Override // n8.f
    public final Object poll() {
        if (this.n) {
            return null;
        }
        boolean z10 = this.o;
        Iterator it = this.k;
        if (!z10) {
            this.o = true;
        } else if (!it.hasNext()) {
            this.n = true;
            return null;
        }
        Object next = it.next();
        m8.i.b(next, "The iterator returned a null value");
        return next;
    }
}
