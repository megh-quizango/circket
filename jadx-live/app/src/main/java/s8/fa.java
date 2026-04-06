package s8;

import g8.v;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class fa extends o8.p implements i8.b, Runnable {
    public final long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f3311q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TimeUnit f3312r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final v.a f3313s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3314t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final LinkedList f3315u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i8.b f3316v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile boolean f3317w;

    public fa(z8.e eVar, long j10, long j11, TimeUnit timeUnit, v.a aVar, int i10) {
        super(eVar, new u8.b());
        this.p = j10;
        this.f3311q = j11;
        this.f3312r = timeUnit;
        this.f3313s = aVar;
        this.f3314t = i10;
        this.f3315u = new LinkedList();
    }

    @Override // i8.b
    public final void dispose() {
        this.m = true;
    }

    @Override // g8.r
    public final void onComplete() {
        this.n = true;
        if (m0()) {
            q0();
        }
        this.k.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.o = th;
        this.n = true;
        if (m0()) {
            q0();
        }
        this.k.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (n0()) {
            Iterator it = this.f3315u.iterator();
            while (it.hasNext()) {
                ((c9.f) it.next()).onNext(obj);
            }
            if (this.f2764j.addAndGet(-1) == 0) {
                return;
            }
        } else {
            this.l.offer(obj);
            if (!m0()) {
                return;
            }
        }
        q0();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3316v, bVar)) {
            this.f3316v = bVar;
            this.k.onSubscribe(this);
            if (this.m) {
                return;
            }
            c9.f fVar = new c9.f(this.f3314t);
            this.f3315u.add(fVar);
            this.k.onNext(fVar);
            this.f3313s.a(new u3.z(4, this, fVar), this.p, this.f3312r);
            v.a aVar = this.f3313s;
            long j10 = this.f3311q;
            aVar.c(this, j10, j10, this.f3312r);
        }
    }

    public final void q0() {
        u8.b bVar = (u8.b) this.l;
        g8.r rVar = this.k;
        LinkedList linkedList = this.f3315u;
        int iAddAndGet = 1;
        while (!this.f3317w) {
            boolean z10 = this.n;
            Object objPoll = bVar.poll();
            boolean z11 = objPoll == null;
            boolean z12 = objPoll instanceof ea;
            if (z10 && (z11 || z12)) {
                bVar.clear();
                Throwable th = this.o;
                if (th != null) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((c9.f) it.next()).onError(th);
                    }
                } else {
                    Iterator it2 = linkedList.iterator();
                    while (it2.hasNext()) {
                        ((c9.f) it2.next()).onComplete();
                    }
                }
                linkedList.clear();
                this.f3313s.dispose();
                return;
            }
            if (z11) {
                iAddAndGet = this.f2764j.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else if (z12) {
                ea eaVar = (ea) objPoll;
                if (!eaVar.b) {
                    linkedList.remove(eaVar.f3303a);
                    eaVar.f3303a.onComplete();
                    if (linkedList.isEmpty() && this.m) {
                        this.f3317w = true;
                    }
                } else if (!this.m) {
                    c9.f fVar = new c9.f(this.f3314t);
                    linkedList.add(fVar);
                    rVar.onNext(fVar);
                    this.f3313s.a(new u3.z(4, this, fVar), this.p, this.f3312r);
                }
            } else {
                Iterator it3 = linkedList.iterator();
                while (it3.hasNext()) {
                    ((c9.f) it3.next()).onNext(objPoll);
                }
            }
        }
        this.f3316v.dispose();
        bVar.clear();
        linkedList.clear();
        this.f3313s.dispose();
    }

    @Override // java.lang.Runnable
    public final void run() {
        ea eaVar = new ea(new c9.f(this.f3314t), true);
        if (!this.m) {
            this.l.offer(eaVar);
        }
        if (m0()) {
            q0();
        }
    }
}
