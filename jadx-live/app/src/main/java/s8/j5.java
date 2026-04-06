package s8;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j5 implements g8.r, i8.b {
    public static final i5[] n = new i5[0];
    public static final i5[] o = new i5[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReference f3362j;
    public final AtomicReference m = new AtomicReference();
    public final AtomicReference k = new AtomicReference(n);
    public final AtomicBoolean l = new AtomicBoolean();

    public j5(AtomicReference atomicReference) {
        this.f3362j = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(i5 i5Var) {
        i5[] i5VarArr;
        while (true) {
            AtomicReference atomicReference = this.k;
            i5[] i5VarArr2 = (i5[]) atomicReference.get();
            int length = i5VarArr2.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (i5VarArr2[i10].equals(i5Var)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                i5VarArr = n;
            } else {
                i5[] i5VarArr3 = new i5[length - 1];
                System.arraycopy(i5VarArr2, 0, i5VarArr3, 0, i10);
                System.arraycopy(i5VarArr2, i10 + 1, i5VarArr3, i10, (length - i10) - 1);
                i5VarArr = i5VarArr3;
            }
            while (!atomicReference.compareAndSet(i5VarArr2, i5VarArr)) {
                if (atomicReference.get() != i5VarArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // i8.b
    public final void dispose() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.k;
        i5[] i5VarArr = o;
        if (((i5[]) atomicReference2.getAndSet(i5VarArr)) != i5VarArr) {
            do {
                atomicReference = this.f3362j;
                if (atomicReference.compareAndSet(this, null)) {
                    break;
                }
            } while (atomicReference.get() == this);
            l8.c.a(this.m);
        }
    }

    @Override // g8.r
    public final void onComplete() {
        AtomicReference atomicReference;
        do {
            atomicReference = this.f3362j;
            if (atomicReference.compareAndSet(this, null)) {
                break;
            }
        } while (atomicReference.get() == this);
        for (i5 i5Var : (i5[]) this.k.getAndSet(o)) {
            i5Var.f3355j.onComplete();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        AtomicReference atomicReference;
        do {
            atomicReference = this.f3362j;
            if (atomicReference.compareAndSet(this, null)) {
                break;
            }
        } while (atomicReference.get() == this);
        i5[] i5VarArr = (i5[]) this.k.getAndSet(o);
        if (i5VarArr.length == 0) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        for (i5 i5Var : i5VarArr) {
            i5Var.f3355j.onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        for (i5 i5Var : (i5[]) this.k.get()) {
            i5Var.f3355j.onNext(obj);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this.m, bVar);
    }
}
