package l8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends AtomicReference implements i8.b {
    public g() {
    }

    @Override // i8.b
    public final void dispose() {
        c.a(this);
    }

    public g(i8.b bVar) {
        lazySet(bVar);
    }
}
