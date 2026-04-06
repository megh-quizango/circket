package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e4 implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.l f3300j;
    public final int k;

    public e4(g8.l lVar, int i10) {
        this.f3300j = lVar;
        this.k = i10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f3300j.replay(this.k);
    }
}
