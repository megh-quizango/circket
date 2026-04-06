package v8;

import g8.v;
import java.util.concurrent.TimeUnit;
import s8.d5;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends v.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l8.e f3895j;
    public final i8.a k;
    public final l8.e l;
    public final d m;
    public volatile boolean n;

    public b(d dVar) {
        this.m = dVar;
        l8.e eVar = new l8.e();
        this.f3895j = eVar;
        i8.a aVar = new i8.a();
        this.k = aVar;
        l8.e eVar2 = new l8.e();
        this.l = eVar2;
        eVar2.a(eVar);
        eVar2.a(aVar);
    }

    @Override // g8.v.a
    public final i8.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.n ? l8.d.f2561j : this.m.d(runnable, j10, timeUnit, this.k);
    }

    @Override // g8.v.a
    public final void b(d5 d5Var) {
        if (this.n) {
            return;
        }
        this.m.d(d5Var, 0L, TimeUnit.MILLISECONDS, this.f3895j);
    }

    @Override // i8.b
    public final void dispose() {
        if (this.n) {
            return;
        }
        this.n = true;
        this.l.dispose();
    }
}
