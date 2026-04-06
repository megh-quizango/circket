package p8;

import ea.f0;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends w8.a implements g8.g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.g f2888j;
    public final n8.e k;
    public final boolean l;
    public final k8.a m;
    public za.b n;
    public volatile boolean o;
    public volatile boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Throwable f2889q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicLong f2890r = new AtomicLong();

    public d(g8.g gVar, int i10, boolean z10, boolean z11, k8.a aVar) {
        this.f2888j = gVar;
        this.m = aVar;
        this.l = z11;
        this.k = z10 ? new u8.d(i10) : new u8.c(i10);
    }

    @Override // g8.g
    public final void a(za.b bVar) {
        if (w8.b.b(this.n, bVar)) {
            this.n = bVar;
            this.f2888j.a(this);
            bVar.request(Long.MAX_VALUE);
        }
    }

    public final boolean c(boolean z10, boolean z11, g8.g gVar) {
        if (this.o) {
            this.k.clear();
            return true;
        }
        if (!z10) {
            return false;
        }
        if (this.l) {
            if (!z11) {
                return false;
            }
            Throwable th = this.f2889q;
            if (th != null) {
                gVar.onError(th);
                return true;
            }
            gVar.onComplete();
            return true;
        }
        Throwable th2 = this.f2889q;
        if (th2 != null) {
            this.k.clear();
            gVar.onError(th2);
            return true;
        }
        if (!z11) {
            return false;
        }
        gVar.onComplete();
        return true;
    }

    @Override // za.b
    public final void cancel() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.n.cancel();
        if (getAndIncrement() == 0) {
            this.k.clear();
        }
    }

    @Override // n8.f
    public final void clear() {
        this.k.clear();
    }

    public final void d() {
        if (getAndIncrement() == 0) {
            n8.e eVar = this.k;
            g8.g gVar = this.f2888j;
            int iAddAndGet = 1;
            while (!c(this.p, eVar.isEmpty(), gVar)) {
                long j10 = this.f2890r.get();
                long j11 = 0;
                while (j11 != j10) {
                    boolean z10 = this.p;
                    Object objPoll = eVar.poll();
                    boolean z11 = objPoll == null;
                    if (c(z10, z11, gVar)) {
                        return;
                    }
                    if (z11) {
                        break;
                    }
                    gVar.onNext(objPoll);
                    j11++;
                }
                if (j11 == j10 && c(this.p, eVar.isEmpty(), gVar)) {
                    return;
                }
                if (j11 != 0 && j10 != Long.MAX_VALUE) {
                    this.f2890r.addAndGet(-j11);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return this.k.isEmpty();
    }

    @Override // g8.g
    public final void onComplete() {
        this.p = true;
        d();
    }

    @Override // g8.g
    public final void onError(Throwable th) {
        this.f2889q = th;
        this.p = true;
        d();
    }

    @Override // g8.g
    public final void onNext(Object obj) {
        if (this.k.offer(obj)) {
            d();
            return;
        }
        this.n.cancel();
        j8.c cVar = new j8.c("Buffer is full");
        try {
            this.m.run();
        } catch (Throwable th) {
            f0.b0(th);
            cVar.initCause(th);
        }
        onError(cVar);
    }

    @Override // n8.f
    public final Object poll() {
        return this.k.poll();
    }

    @Override // za.b
    public final void request(long j10) {
        if (w8.b.a(j10)) {
            p9.a.g(this.f2890r, j10);
            d();
        }
    }
}
