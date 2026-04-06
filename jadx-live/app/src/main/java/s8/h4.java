package s8;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h4 implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.l f3347j;
    public final long k;
    public final TimeUnit l;
    public final g8.v m;

    public h4(g8.l lVar, long j10, TimeUnit timeUnit, g8.v vVar) {
        this.f3347j = lVar;
        this.k = j10;
        this.l = timeUnit;
        this.m = vVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f3347j.replay(this.k, this.l, this.m);
    }
}
