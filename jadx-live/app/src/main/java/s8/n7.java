package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n7 extends AtomicInteger implements i8.b {
    public final k8.d k;
    public final g8.p m;
    public final g8.p n;
    public volatile boolean o;
    public Object p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f3409q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Object f3410r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g8.r[] f3411s;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3408j = 0;
    public final l8.a l = new l8.a(2);

    public n7(g8.r rVar, int i10, g8.p pVar, g8.p pVar2, k8.d dVar) {
        this.f3410r = rVar;
        this.m = pVar;
        this.n = pVar2;
        this.k = dVar;
        this.f3411s = new o7[]{new o7(this, 0, i10), new o7(this, 1, i10)};
    }

    public final void a() {
        Throwable th;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        switch (this.f3408j) {
            case 0:
                if (getAndIncrement() == 0) {
                    o7[] o7VarArr = (o7[]) this.f3411s;
                    o7 o7Var = o7VarArr[0];
                    u8.d dVar = o7Var.k;
                    o7 o7Var2 = o7VarArr[1];
                    u8.d dVar2 = o7Var2.k;
                    int iAddAndGet = 1;
                    while (!this.o) {
                        boolean z10 = o7Var.m;
                        if (z10 && (th2 = o7Var.n) != null) {
                            this.o = true;
                            dVar.clear();
                            dVar2.clear();
                            ((g8.r) this.f3410r).onError(th2);
                        } else {
                            boolean z11 = o7Var2.m;
                            if (z11 && (th = o7Var2.n) != null) {
                                this.o = true;
                                dVar.clear();
                                dVar2.clear();
                                ((g8.r) this.f3410r).onError(th);
                            } else {
                                if (this.p == null) {
                                    this.p = dVar.poll();
                                }
                                boolean z12 = this.p == null;
                                if (this.f3409q == null) {
                                    this.f3409q = dVar2.poll();
                                }
                                Object obj = this.f3409q;
                                boolean z13 = obj == null;
                                if (z10 && z11 && z12 && z13) {
                                    ((g8.r) this.f3410r).onNext(Boolean.TRUE);
                                    ((g8.r) this.f3410r).onComplete();
                                } else if (z10 && z11 && z12 != z13) {
                                    this.o = true;
                                    dVar.clear();
                                    dVar2.clear();
                                    ((g8.r) this.f3410r).onNext(Boolean.FALSE);
                                    ((g8.r) this.f3410r).onComplete();
                                } else {
                                    if (!z12 && !z13) {
                                        try {
                                            k8.d dVar3 = this.k;
                                            Object obj2 = this.p;
                                            ((b4.c) dVar3).getClass();
                                            if (!m8.i.a(obj2, obj)) {
                                                this.o = true;
                                                dVar.clear();
                                                dVar2.clear();
                                                ((g8.r) this.f3410r).onNext(Boolean.FALSE);
                                                ((g8.r) this.f3410r).onComplete();
                                            } else {
                                                this.p = null;
                                                this.f3409q = null;
                                            }
                                        } catch (Throwable th5) {
                                            ea.f0.b0(th5);
                                            this.o = true;
                                            dVar.clear();
                                            dVar2.clear();
                                            ((g8.r) this.f3410r).onError(th5);
                                            return;
                                        }
                                    }
                                    if (z12 || z13) {
                                        iAddAndGet = addAndGet(-iAddAndGet);
                                        if (iAddAndGet == 0) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                    dVar.clear();
                    dVar2.clear();
                    break;
                }
                break;
            default:
                if (getAndIncrement() == 0) {
                    o7[] o7VarArr2 = (o7[]) this.f3411s;
                    o7 o7Var3 = o7VarArr2[0];
                    u8.d dVar4 = o7Var3.k;
                    o7 o7Var4 = o7VarArr2[1];
                    u8.d dVar5 = o7Var4.k;
                    int iAddAndGet2 = 1;
                    while (!this.o) {
                        boolean z14 = o7Var3.m;
                        if (z14 && (th4 = o7Var3.n) != null) {
                            this.o = true;
                            dVar4.clear();
                            dVar5.clear();
                            ((g8.x) this.f3410r).onError(th4);
                        } else {
                            boolean z15 = o7Var4.m;
                            if (z15 && (th3 = o7Var4.n) != null) {
                                this.o = true;
                                dVar4.clear();
                                dVar5.clear();
                                ((g8.x) this.f3410r).onError(th3);
                            } else {
                                if (this.p == null) {
                                    this.p = dVar4.poll();
                                }
                                boolean z16 = this.p == null;
                                if (this.f3409q == null) {
                                    this.f3409q = dVar5.poll();
                                }
                                Object obj3 = this.f3409q;
                                boolean z17 = obj3 == null;
                                if (z14 && z15 && z16 && z17) {
                                    ((g8.x) this.f3410r).onSuccess(Boolean.TRUE);
                                } else if (z14 && z15 && z16 != z17) {
                                    this.o = true;
                                    dVar4.clear();
                                    dVar5.clear();
                                    ((g8.x) this.f3410r).onSuccess(Boolean.FALSE);
                                } else {
                                    if (!z16 && !z17) {
                                        try {
                                            k8.d dVar6 = this.k;
                                            Object obj4 = this.p;
                                            ((b4.c) dVar6).getClass();
                                            if (!m8.i.a(obj4, obj3)) {
                                                this.o = true;
                                                dVar4.clear();
                                                dVar5.clear();
                                                ((g8.x) this.f3410r).onSuccess(Boolean.FALSE);
                                            } else {
                                                this.p = null;
                                                this.f3409q = null;
                                            }
                                        } catch (Throwable th6) {
                                            ea.f0.b0(th6);
                                            this.o = true;
                                            dVar4.clear();
                                            dVar5.clear();
                                            ((g8.x) this.f3410r).onError(th6);
                                            return;
                                        }
                                    }
                                    if (z16 || z17) {
                                        iAddAndGet2 = addAndGet(-iAddAndGet2);
                                        if (iAddAndGet2 == 0) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                    dVar4.clear();
                    dVar5.clear();
                    break;
                }
                break;
        }
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3408j) {
            case 0:
                if (!this.o) {
                    this.o = true;
                    this.l.dispose();
                    if (getAndIncrement() == 0) {
                        o7[] o7VarArr = (o7[]) this.f3411s;
                        o7VarArr[0].k.clear();
                        o7VarArr[1].k.clear();
                    }
                }
                break;
            default:
                if (!this.o) {
                    this.o = true;
                    this.l.dispose();
                    if (getAndIncrement() == 0) {
                        o7[] o7VarArr2 = (o7[]) this.f3411s;
                        o7VarArr2[0].k.clear();
                        o7VarArr2[1].k.clear();
                    }
                }
                break;
        }
    }

    public n7(g8.x xVar, int i10, g8.p pVar, g8.p pVar2, k8.d dVar) {
        this.f3410r = xVar;
        this.m = pVar;
        this.n = pVar2;
        this.k = dVar;
        this.f3411s = new o7[]{new o7(this, 0, i10, (byte) 0), new o7(this, 1, i10, (byte) 0)};
    }
}
