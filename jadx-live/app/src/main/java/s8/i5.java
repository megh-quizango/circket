package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i5 extends AtomicReference implements i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3355j;

    public i5(g8.r rVar) {
        this.f3355j = rVar;
    }

    @Override // i8.b
    public final void dispose() {
        Object andSet = getAndSet(this);
        if (andSet == null || andSet == this) {
            return;
        }
        ((j5) andSet).a(this);
    }
}
