package aa;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements h, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f161a;
    public final int b;
    public final int c;

    public u(h sequence, int i10, int i11) {
        kotlin.jvm.internal.s.g(sequence, "sequence");
        this.f161a = sequence;
        this.b = i10;
        this.c = i11;
        if (i10 < 0) {
            throw new IllegalArgumentException(a5.a.h(i10, "startIndex should be non-negative, but is ").toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(a5.a.h(i11, "endIndex should be non-negative, but is ").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("endIndex should be not less than startIndex, but was ", i11, " < ", i10).toString());
        }
    }

    @Override // aa.d
    public final h a(int i10) {
        int i11 = this.c;
        int i12 = this.b;
        return i10 >= i11 - i12 ? e.f152a : new u(this.f161a, i12 + i10, i11);
    }

    @Override // aa.d
    public final h b(int i10) {
        int i11 = this.c;
        int i12 = this.b;
        return i10 >= i11 - i12 ? this : new u(this.f161a, i12, i10 + i12);
    }

    @Override // aa.h
    public final Iterator iterator() {
        return new f(this);
    }
}
