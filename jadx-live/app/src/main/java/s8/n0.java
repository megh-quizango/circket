package s8;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends a implements g8.r {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final m0[] f3398t = new m0[0];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m0[] f3399u = new m0[0];
    public final AtomicBoolean k;
    public final int l;
    public final AtomicReference m;
    public volatile long n;
    public final f1.i o;
    public f1.i p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3400q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Throwable f3401r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f3402s;

    public n0(g8.l<Object> lVar, int i10) {
        super(lVar);
        this.l = i10;
        this.k = new AtomicBoolean();
        f1.i iVar = new f1.i(i10);
        this.o = iVar;
        this.p = iVar;
        this.m = new AtomicReference(f3398t);
    }

    public final void d(m0 m0Var) {
        if (m0Var.getAndIncrement() != 0) {
            return;
        }
        long j10 = m0Var.n;
        int i10 = m0Var.m;
        f1.i iVar = m0Var.l;
        g8.r rVar = m0Var.f3389j;
        int i11 = this.l;
        int iAddAndGet = 1;
        while (!m0Var.o) {
            boolean z10 = this.f3402s;
            boolean z11 = this.n == j10;
            if (z10 && z11) {
                m0Var.l = null;
                Throwable th = this.f3401r;
                if (th != null) {
                    rVar.onError(th);
                    return;
                } else {
                    rVar.onComplete();
                    return;
                }
            }
            if (z11) {
                m0Var.n = j10;
                m0Var.m = i10;
                m0Var.l = iVar;
                iAddAndGet = m0Var.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                if (i10 == i11) {
                    iVar = (f1.i) iVar.k;
                    i10 = 0;
                }
                rVar.onNext(((Object[]) iVar.f1989j)[i10]);
                i10++;
                j10++;
            }
        }
        m0Var.l = null;
    }

    @Override // g8.r
    public final void onComplete() {
        this.f3402s = true;
        for (m0 m0Var : (m0[]) this.m.getAndSet(f3399u)) {
            d(m0Var);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3401r = th;
        this.f3402s = true;
        for (m0 m0Var : (m0[]) this.m.getAndSet(f3399u)) {
            d(m0Var);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        int i10 = this.f3400q;
        if (i10 == this.l) {
            f1.i iVar = new f1.i(i10);
            ((Object[]) iVar.f1989j)[0] = obj;
            this.f3400q = 1;
            this.p.k = iVar;
            this.p = iVar;
        } else {
            ((Object[]) this.p.f1989j)[i10] = obj;
            this.f3400q = i10 + 1;
        }
        this.n++;
        for (m0 m0Var : (m0[]) this.m.get()) {
            d(m0Var);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        m0 m0Var = new m0(rVar, this);
        rVar.onSubscribe(m0Var);
        loop0: while (true) {
            AtomicReference atomicReference = this.m;
            m0[] m0VarArr = (m0[]) atomicReference.get();
            if (m0VarArr != f3399u) {
                int length = m0VarArr.length;
                m0[] m0VarArr2 = new m0[length + 1];
                System.arraycopy(m0VarArr, 0, m0VarArr2, 0, length);
                m0VarArr2[length] = m0Var;
                while (!atomicReference.compareAndSet(m0VarArr, m0VarArr2)) {
                    if (atomicReference.get() != m0VarArr) {
                        break;
                    }
                }
                break loop0;
            }
            break;
        }
        AtomicBoolean atomicBoolean = this.k;
        if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
            d(m0Var);
        } else {
            ((g8.p) this.f3248j).subscribe(this);
        }
    }
}
