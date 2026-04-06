package s8;

import g8.v;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ca extends o8.p implements i8.b {
    public volatile boolean A;
    public final l8.g B;
    public final long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TimeUnit f3265q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g8.v f3266r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3267s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f3268t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f3269u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final v.a f3270v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f3271w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f3272x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i8.b f3273y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public c9.f f3274z;

    public ca(z8.e eVar, long j10, TimeUnit timeUnit, g8.v vVar, int i10, long j11, boolean z10) {
        super(eVar, new u8.b());
        this.B = new l8.g();
        this.p = j10;
        this.f3265q = timeUnit;
        this.f3266r = vVar;
        this.f3267s = i10;
        this.f3269u = j11;
        this.f3268t = z10;
        if (z10) {
            this.f3270v = vVar.b();
        } else {
            this.f3270v = null;
        }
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
        if (this.A) {
            return;
        }
        if (n0()) {
            c9.f fVar = this.f3274z;
            fVar.onNext(obj);
            long j10 = this.f3271w + 1;
            if (j10 >= this.f3269u) {
                this.f3272x++;
                this.f3271w = 0L;
                fVar.onComplete();
                c9.f fVar2 = new c9.f(this.f3267s);
                this.f3274z = fVar2;
                this.k.onNext(fVar2);
                if (this.f3268t) {
                    ((i8.b) this.B.get()).dispose();
                    v.a aVar = this.f3270v;
                    ba baVar = new ba(this.f3272x, this);
                    long j11 = this.p;
                    l8.c.c(this.B, aVar.c(baVar, j11, j11, this.f3265q));
                }
            } else {
                this.f3271w = j10;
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
        i8.b bVarE;
        if (l8.c.f(this.f3273y, bVar)) {
            this.f3273y = bVar;
            g8.r rVar = this.k;
            rVar.onSubscribe(this);
            if (this.m) {
                return;
            }
            c9.f fVar = new c9.f(this.f3267s);
            this.f3274z = fVar;
            rVar.onNext(fVar);
            ba baVar = new ba(this.f3272x, this);
            if (this.f3268t) {
                v.a aVar = this.f3270v;
                long j10 = this.p;
                bVarE = aVar.c(baVar, j10, j10, this.f3265q);
            } else {
                g8.v vVar = this.f3266r;
                long j11 = this.p;
                bVarE = vVar.e(baVar, j11, j11, this.f3265q);
            }
            l8.g gVar = this.B;
            gVar.getClass();
            l8.c.c(gVar, bVarE);
        }
    }

    public final void q0() {
        c9.f fVar;
        u8.b bVar = (u8.b) this.l;
        g8.r rVar = this.k;
        c9.f fVar2 = this.f3274z;
        int iAddAndGet = 1;
        while (!this.A) {
            boolean z10 = this.n;
            Object objPoll = bVar.poll();
            boolean z11 = objPoll == null;
            boolean z12 = objPoll instanceof ba;
            if (z10 && (z11 || z12)) {
                this.f3274z = null;
                bVar.clear();
                Throwable th = this.o;
                if (th != null) {
                    fVar2.onError(th);
                } else {
                    fVar2.onComplete();
                }
                l8.c.a(this.B);
                v.a aVar = this.f3270v;
                if (aVar != null) {
                    aVar.dispose();
                    return;
                }
                return;
            }
            if (z11) {
                iAddAndGet = this.f2764j.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else if (z12) {
                ba baVar = (ba) objPoll;
                if (!this.f3268t || this.f3272x == baVar.f3255j) {
                    fVar2.onComplete();
                    this.f3271w = 0L;
                    fVar = new c9.f(this.f3267s);
                    this.f3274z = fVar;
                    rVar.onNext(fVar);
                    fVar2 = fVar;
                }
            } else {
                fVar2.onNext(objPoll);
                long j10 = this.f3271w + 1;
                if (j10 >= this.f3269u) {
                    this.f3272x++;
                    this.f3271w = 0L;
                    fVar2.onComplete();
                    fVar = new c9.f(this.f3267s);
                    this.f3274z = fVar;
                    this.k.onNext(fVar);
                    if (this.f3268t) {
                        i8.b bVar2 = (i8.b) this.B.get();
                        bVar2.dispose();
                        v.a aVar2 = this.f3270v;
                        ba baVar2 = new ba(this.f3272x, this);
                        long j11 = this.p;
                        i8.b bVarC = aVar2.c(baVar2, j11, j11, this.f3265q);
                        if (!this.B.compareAndSet(bVar2, bVarC)) {
                            bVarC.dispose();
                        }
                    }
                    fVar2 = fVar;
                } else {
                    this.f3271w = j10;
                }
            }
        }
        this.f3273y.dispose();
        bVar.clear();
        l8.c.a(this.B);
        v.a aVar3 = this.f3270v;
        if (aVar3 != null) {
            aVar3.dispose();
        }
    }
}
