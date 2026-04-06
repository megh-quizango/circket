package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m5 extends AtomicReference implements i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3393j;

    public m5(g8.r rVar, n5 n5Var) {
        this.f3393j = rVar;
        lazySet(n5Var);
    }

    @Override // i8.b
    public final void dispose() {
        n5 n5Var = (n5) getAndSet(null);
        if (n5Var != null) {
            n5Var.a(this);
        }
    }
}
