package o8;

import ea.f0;
import g8.r;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p extends f0 implements r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicInteger f2764j = new AtomicInteger();
    public final r k;
    public final n8.e l;
    public volatile boolean m;
    public volatile boolean n;
    public Throwable o;

    public p(r rVar, n8.e eVar) {
        this.k = rVar;
        this.l = eVar;
    }

    public void l0(r rVar, Object obj) {
    }

    public final boolean m0() {
        return this.f2764j.getAndIncrement() == 0;
    }

    public final boolean n0() {
        AtomicInteger atomicInteger = this.f2764j;
        return atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1);
    }

    public final void o0(Object obj, i8.b bVar) {
        AtomicInteger atomicInteger = this.f2764j;
        int i10 = atomicInteger.get();
        r rVar = this.k;
        n8.e eVar = this.l;
        if (i10 == 0 && atomicInteger.compareAndSet(0, 1)) {
            l0(rVar, obj);
            if (atomicInteger.addAndGet(-1) == 0) {
                return;
            }
        } else {
            eVar.offer(obj);
            if (!m0()) {
                return;
            }
        }
        pa.e.v(eVar, rVar, bVar, this);
    }

    public final void p0(Object obj, i8.b bVar) {
        AtomicInteger atomicInteger = this.f2764j;
        int i10 = atomicInteger.get();
        r rVar = this.k;
        n8.e eVar = this.l;
        if (i10 != 0 || !atomicInteger.compareAndSet(0, 1)) {
            eVar.offer(obj);
            if (!m0()) {
                return;
            }
        } else if (eVar.isEmpty()) {
            l0(rVar, obj);
            if (atomicInteger.addAndGet(-1) == 0) {
                return;
            }
        } else {
            eVar.offer(obj);
        }
        pa.e.v(eVar, rVar, bVar, this);
    }
}
