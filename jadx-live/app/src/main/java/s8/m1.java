package s8;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m1 extends AtomicReference implements Runnable, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f3390j;
    public final long k;
    public final n1 l;
    public final AtomicBoolean m = new AtomicBoolean();

    public m1(Object obj, long j10, n1 n1Var) {
        this.f3390j = obj;
        this.k = j10;
        this.l = n1Var;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.m.compareAndSet(false, true)) {
            n1 n1Var = this.l;
            long j10 = this.k;
            Object obj = this.f3390j;
            if (j10 == n1Var.p) {
                n1Var.f3403j.onNext(obj);
                l8.c.a(this);
            }
        }
    }
}
