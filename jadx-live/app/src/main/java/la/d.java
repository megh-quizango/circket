package la;

import ea.y;
import ja.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends g {
    public static final d k = new d(k.c, k.d, k.e, k.f2577a);

    @Override // la.g, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // ea.y
    public final y limitedParallelism(int i10, String str) {
        com.bumptech.glide.d.w(i10);
        return i10 >= k.c ? str != null ? new r(this, str) : this : super.limitedParallelism(i10, str);
    }

    @Override // ea.y
    public final String toString() {
        return "Dispatchers.Default";
    }
}
