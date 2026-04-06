package s8;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n5 extends AtomicReference implements g8.r, i8.b {
    public static final m5[] n = new m5[0];
    public static final m5[] o = new m5[0];
    public final AtomicReference k;
    public Throwable m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f3407j = new AtomicBoolean();
    public final AtomicReference l = new AtomicReference();

    public n5(AtomicReference atomicReference) {
        this.k = atomicReference;
        lazySet(n);
    }

    public final void a(m5 m5Var) {
        m5[] m5VarArr;
        m5[] m5VarArr2;
        do {
            m5VarArr = (m5[]) get();
            int length = m5VarArr.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (m5VarArr[i10] == m5Var) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length != 1) {
                m5VarArr2 = new m5[length - 1];
                System.arraycopy(m5VarArr, 0, m5VarArr2, 0, i10);
                System.arraycopy(m5VarArr, i10 + 1, m5VarArr2, i10, (length - i10) - 1);
            } else {
                m5VarArr2 = n;
            }
        } while (!compareAndSet(m5VarArr, m5VarArr2));
    }

    @Override // i8.b
    public final void dispose() {
        AtomicReference atomicReference;
        getAndSet(o);
        do {
            atomicReference = this.k;
            if (atomicReference.compareAndSet(this, null)) {
                break;
            }
        } while (atomicReference.get() == this);
        l8.c.a(this.l);
    }

    @Override // g8.r
    public final void onComplete() {
        this.l.lazySet(l8.c.f2560j);
        for (m5 m5Var : (m5[]) getAndSet(o)) {
            m5Var.f3393j.onComplete();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.m = th;
        this.l.lazySet(l8.c.f2560j);
        for (m5 m5Var : (m5[]) getAndSet(o)) {
            m5Var.f3393j.onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        for (m5 m5Var : (m5[]) get()) {
            m5Var.f3393j.onNext(obj);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this.l, bVar);
    }
}
