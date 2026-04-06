package s8;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j6 extends AtomicInteger implements i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p6 f3363j;
    public final g8.r k;
    public Serializable l;
    public volatile boolean m;

    public j6(p6 p6Var, g8.r rVar) {
        this.f3363j = p6Var;
        this.k = rVar;
    }

    @Override // i8.b
    public final void dispose() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.f3363j.a(this);
        this.l = null;
    }
}
