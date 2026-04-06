package p8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends AtomicInteger implements g8.g, za.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.g f2893j;
    public za.b k;
    public volatile boolean l;
    public Throwable m;
    public volatile boolean n;
    public final AtomicLong o = new AtomicLong();
    public final AtomicReference p = new AtomicReference();

    public j(g8.g gVar) {
        this.f2893j = gVar;
    }

    @Override // g8.g
    public final void a(za.b bVar) {
        if (w8.b.b(this.k, bVar)) {
            this.k = bVar;
            this.f2893j.a(this);
            bVar.request(Long.MAX_VALUE);
        }
    }

    public final boolean b(boolean z10, boolean z11, g8.g gVar, AtomicReference atomicReference) {
        if (this.n) {
            atomicReference.lazySet(null);
            return true;
        }
        if (!z10) {
            return false;
        }
        Throwable th = this.m;
        if (th != null) {
            atomicReference.lazySet(null);
            gVar.onError(th);
            return true;
        }
        if (!z11) {
            return false;
        }
        gVar.onComplete();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r7 != r1.get()) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        r9 = r13.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        if (r2.get() != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (b(r9, r10, r0, r2) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        if (r7 == 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        p9.a.E(r1, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        r4 = addAndGet(-r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r13 = this;
            int r0 = r13.getAndIncrement()
            if (r0 == 0) goto L7
            goto L5e
        L7:
            g8.g r0 = r13.f2893j
            java.util.concurrent.atomic.AtomicLong r1 = r13.o
            java.util.concurrent.atomic.AtomicReference r2 = r13.p
            r3 = 1
            r4 = r3
        Lf:
            r5 = 0
            r7 = r5
        L12:
            long r9 = r1.get()
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L38
            boolean r9 = r13.l
            r11 = 0
            java.lang.Object r11 = r2.getAndSet(r11)
            if (r11 != 0) goto L26
            r12 = r3
            goto L27
        L26:
            r12 = r10
        L27:
            boolean r9 = r13.b(r9, r12, r0, r2)
            if (r9 == 0) goto L2e
            goto L5e
        L2e:
            if (r12 == 0) goto L31
            goto L38
        L31:
            r0.onNext(r11)
            r9 = 1
            long r7 = r7 + r9
            goto L12
        L38:
            long r11 = r1.get()
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r9 != 0) goto L50
            boolean r9 = r13.l
            java.lang.Object r11 = r2.get()
            if (r11 != 0) goto L49
            r10 = r3
        L49:
            boolean r9 = r13.b(r9, r10, r0, r2)
            if (r9 == 0) goto L50
            goto L5e
        L50:
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 == 0) goto L57
            p9.a.E(r1, r7)
        L57:
            int r4 = -r4
            int r4 = r13.addAndGet(r4)
            if (r4 != 0) goto Lf
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p8.j.c():void");
    }

    @Override // za.b
    public final void cancel() {
        if (this.n) {
            return;
        }
        this.n = true;
        this.k.cancel();
        if (getAndIncrement() == 0) {
            this.p.lazySet(null);
        }
    }

    @Override // g8.g
    public final void onComplete() {
        this.l = true;
        c();
    }

    @Override // g8.g
    public final void onError(Throwable th) {
        this.m = th;
        this.l = true;
        c();
    }

    @Override // g8.g
    public final void onNext(Object obj) {
        this.p.lazySet(obj);
        c();
    }

    @Override // za.b
    public final void request(long j10) {
        if (w8.b.a(j10)) {
            p9.a.g(this.o, j10);
            c();
        }
    }
}
