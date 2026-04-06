package aa;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements h, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f162a;
    public final int b;

    public v(h sequence, int i10) {
        kotlin.jvm.internal.s.g(sequence, "sequence");
        this.f162a = sequence;
        this.b = i10;
        if (i10 < 0) {
            throw new IllegalArgumentException(a5.a.i("count must be non-negative, but was ", i10, '.').toString());
        }
    }

    @Override // aa.d
    public final h a(int i10) {
        int i11 = this.b;
        return i10 >= i11 ? e.f152a : new u(this.f162a, i10, i11);
    }

    @Override // aa.d
    public final h b(int i10) {
        return i10 >= this.b ? this : new v(this.f162a, i10);
    }

    @Override // aa.h
    public final Iterator iterator() {
        return new b(this);
    }
}
