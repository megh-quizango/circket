package s8;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ma extends AtomicInteger implements i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3396j;
    public final k8.n k;
    public final na[] l;
    public final Object[] m;
    public final boolean n;
    public volatile boolean o;

    public ma(int i10, g8.r rVar, k8.n nVar, boolean z10) {
        this.f3396j = rVar;
        this.k = nVar;
        this.l = new na[i10];
        this.m = new Object[i10];
        this.n = z10;
    }

    public final void a() {
        na[] naVarArr = this.l;
        for (na naVar : naVarArr) {
            naVar.k.clear();
        }
        for (na naVar2 : naVarArr) {
            l8.c.a(naVar2.n);
        }
    }

    public final void b() {
        Throwable th;
        if (getAndIncrement() != 0) {
            return;
        }
        na[] naVarArr = this.l;
        g8.r rVar = this.f3396j;
        Object[] objArr = this.m;
        boolean z10 = this.n;
        int iAddAndGet = 1;
        while (true) {
            int i10 = 0;
            int i11 = 0;
            for (na naVar : naVarArr) {
                if (objArr[i11] == null) {
                    boolean z11 = naVar.l;
                    Object objPoll = naVar.k.poll();
                    boolean z12 = objPoll == null;
                    if (this.o) {
                        a();
                        return;
                    }
                    if (z11) {
                        if (!z10) {
                            Throwable th2 = naVar.m;
                            if (th2 != null) {
                                this.o = true;
                                a();
                                rVar.onError(th2);
                                return;
                            } else if (z12) {
                                this.o = true;
                                a();
                                rVar.onComplete();
                                return;
                            }
                        } else if (z12) {
                            Throwable th3 = naVar.m;
                            this.o = true;
                            a();
                            if (th3 != null) {
                                rVar.onError(th3);
                                return;
                            } else {
                                rVar.onComplete();
                                return;
                            }
                        }
                    }
                    if (z12) {
                        i10++;
                    } else {
                        objArr[i11] = objPoll;
                    }
                } else if (naVar.l && !z10 && (th = naVar.m) != null) {
                    this.o = true;
                    a();
                    rVar.onError(th);
                    return;
                }
                i11++;
            }
            if (i10 != 0) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                try {
                    Object objApply = this.k.apply(objArr.clone());
                    m8.i.b(objApply, "The zipper returned a null value");
                    rVar.onNext(objApply);
                    Arrays.fill(objArr, (Object) null);
                } catch (Throwable th4) {
                    ea.f0.b0(th4);
                    a();
                    rVar.onError(th4);
                    return;
                }
            }
        }
    }

    @Override // i8.b
    public final void dispose() {
        if (this.o) {
            return;
        }
        this.o = true;
        for (na naVar : this.l) {
            l8.c.a(naVar.n);
        }
        if (getAndIncrement() == 0) {
            for (na naVar2 : this.l) {
                naVar2.k.clear();
            }
        }
    }
}
