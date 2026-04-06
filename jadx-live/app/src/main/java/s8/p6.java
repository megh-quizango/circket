package s8;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p6 extends AtomicReference implements g8.r, i8.b {
    public static final j6[] n = new j6[0];
    public static final j6[] o = new j6[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n6 f3433j;
    public boolean k;
    public final AtomicReference l = new AtomicReference(n);
    public final AtomicBoolean m = new AtomicBoolean();

    public p6(n6 n6Var) {
        this.f3433j = n6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(j6 j6Var) {
        j6[] j6VarArr;
        while (true) {
            AtomicReference atomicReference = this.l;
            j6[] j6VarArr2 = (j6[]) atomicReference.get();
            int length = j6VarArr2.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (j6VarArr2[i10].equals(j6Var)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                j6VarArr = n;
            } else {
                j6[] j6VarArr3 = new j6[length - 1];
                System.arraycopy(j6VarArr2, 0, j6VarArr3, 0, i10);
                System.arraycopy(j6VarArr2, i10 + 1, j6VarArr3, i10, (length - i10) - 1);
                j6VarArr = j6VarArr3;
            }
            while (!atomicReference.compareAndSet(j6VarArr2, j6VarArr)) {
                if (atomicReference.get() != j6VarArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // i8.b
    public final void dispose() {
        this.l.set(o);
        l8.c.a(this);
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.k) {
            return;
        }
        this.k = true;
        n6 n6Var = this.f3433j;
        n6Var.complete();
        for (j6 j6Var : (j6[]) this.l.getAndSet(o)) {
            n6Var.a(j6Var);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.k) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.k = true;
        n6 n6Var = this.f3433j;
        n6Var.b(th);
        for (j6 j6Var : (j6[]) this.l.getAndSet(o)) {
            n6Var.a(j6Var);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.k) {
            return;
        }
        n6 n6Var = this.f3433j;
        n6Var.c(obj);
        for (j6 j6Var : (j6[]) this.l.get()) {
            n6Var.a(j6Var);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.e(this, bVar)) {
            for (j6 j6Var : (j6[]) this.l.get()) {
                this.f3433j.a(j6Var);
            }
        }
    }
}
