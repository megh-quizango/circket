package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r6 implements i6 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3455j;
    public final long k;
    public final TimeUnit l;
    public final g8.v m;

    public r6(int i10, long j10, TimeUnit timeUnit, g8.v vVar) {
        this.f3455j = i10;
        this.k = j10;
        this.l = timeUnit;
        this.m = vVar;
    }

    @Override // s8.i6
    public final n6 call() {
        return new s6(this.f3455j, this.k, this.l, this.m);
    }
}
