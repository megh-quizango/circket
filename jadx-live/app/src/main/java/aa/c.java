package aa;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements h, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f151a;
    public final int b;

    public c(h sequence, int i10) {
        kotlin.jvm.internal.s.g(sequence, "sequence");
        this.f151a = sequence;
        this.b = i10;
        if (i10 < 0) {
            throw new IllegalArgumentException(a5.a.i("count must be non-negative, but was ", i10, '.').toString());
        }
    }

    @Override // aa.d
    public final h a(int i10) {
        int i11 = this.b + i10;
        return i11 < 0 ? new c(this, i10) : new c(this.f151a, i11);
    }

    @Override // aa.d
    public final h b(int i10) {
        int i11 = this.b;
        int i12 = i11 + i10;
        return i12 < 0 ? new v(this, i10) : new u(this.f151a, i11, i12);
    }

    @Override // aa.h
    public final Iterator iterator() {
        return new b(this);
    }
}
