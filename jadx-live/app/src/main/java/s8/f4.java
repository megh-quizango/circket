package s8;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f4 implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.l f3305j;
    public final int k;
    public final long l;
    public final TimeUnit m;
    public final g8.v n;

    public f4(g8.l lVar, int i10, long j10, TimeUnit timeUnit, g8.v vVar) {
        this.f3305j = lVar;
        this.k = i10;
        this.l = j10;
        this.m = timeUnit;
        this.n = vVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f3305j.replay(this.k, this.l, this.m, this.n);
    }
}
