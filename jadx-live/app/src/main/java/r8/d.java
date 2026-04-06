package r8;

import g8.r;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends AtomicInteger implements r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3092j;
    public final r k;
    public final k8.n l;
    public final x8.c m;
    public final u8.d n;
    public final x8.f o;
    public i8.b p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3093q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f3094r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f3095s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile int f3096t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicReference f3097u;

    public d(int i10, int i11, r rVar, k8.n nVar, x8.f fVar) {
        this.f3092j = i11;
        switch (i11) {
            case 1:
                this.k = rVar;
                this.l = nVar;
                this.o = fVar;
                this.m = new x8.c();
                this.f3097u = new a(this, 2);
                this.n = new u8.d(i10);
                break;
            default:
                this.k = rVar;
                this.l = nVar;
                this.o = fVar;
                this.m = new x8.c();
                this.f3097u = new a(this, 1);
                this.n = new u8.d(i10);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        r2.clear();
        r10.f3095s = null;
        r0.onError(x8.h.b(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d9, code lost:
    
        r2.clear();
        r10.f3095s = null;
        r0.onError(x8.h.b(r3));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r8.d.a():void");
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3092j) {
            case 0:
                this.f3094r = true;
                this.p.dispose();
                a aVar = (a) this.f3097u;
                aVar.getClass();
                l8.c.a(aVar);
                if (getAndIncrement() == 0) {
                    this.n.clear();
                    this.f3095s = null;
                }
                break;
            default:
                this.f3094r = true;
                this.p.dispose();
                a aVar2 = (a) this.f3097u;
                aVar2.getClass();
                l8.c.a(aVar2);
                if (getAndIncrement() == 0) {
                    this.n.clear();
                    this.f3095s = null;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3092j) {
            case 0:
                this.f3093q = true;
                a();
                break;
            default:
                this.f3093q = true;
                a();
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3092j) {
            case 0:
                x8.c cVar = this.m;
                cVar.getClass();
                if (!x8.h.a(cVar, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    if (this.o == x8.f.f3990j) {
                        a aVar = (a) this.f3097u;
                        aVar.getClass();
                        l8.c.a(aVar);
                    }
                    this.f3093q = true;
                    a();
                }
                break;
            default:
                x8.c cVar2 = this.m;
                cVar2.getClass();
                if (!x8.h.a(cVar2, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    if (this.o == x8.f.f3990j) {
                        a aVar2 = (a) this.f3097u;
                        aVar2.getClass();
                        l8.c.a(aVar2);
                    }
                    this.f3093q = true;
                    a();
                }
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3092j) {
            case 0:
                this.n.offer(obj);
                a();
                break;
            default:
                this.n.offer(obj);
                a();
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3092j) {
            case 0:
                if (l8.c.f(this.p, bVar)) {
                    this.p = bVar;
                    this.k.onSubscribe(this);
                }
                break;
            default:
                if (l8.c.f(this.p, bVar)) {
                    this.p = bVar;
                    this.k.onSubscribe(this);
                }
                break;
        }
    }
}
