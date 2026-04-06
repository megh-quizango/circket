package p3;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends e0 {
    public static e0 g(int i10) {
        return i10 < 0 ? e0.b : i10 > 0 ? e0.c : e0.f2834a;
    }

    @Override // p3.e0
    public final e0 a(int i10, int i11) {
        return g(Integer.compare(i10, i11));
    }

    @Override // p3.e0
    public final e0 b(long j10, long j11) {
        return g(Long.compare(j10, j11));
    }

    @Override // p3.e0
    public final e0 c(Object obj, Object obj2, Comparator comparator) {
        return g(comparator.compare(obj, obj2));
    }

    @Override // p3.e0
    public final e0 d(boolean z10, boolean z11) {
        return g(Boolean.compare(z10, z11));
    }

    @Override // p3.e0
    public final e0 e(boolean z10, boolean z11) {
        return g(Boolean.compare(z11, z10));
    }

    @Override // p3.e0
    public final int f() {
        return 0;
    }
}
