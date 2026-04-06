package c9;

import g8.r;
import java.util.concurrent.atomic.AtomicReference;
import m8.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends d {
    public static final a[] l = new a[0];
    public static final a[] m = new a[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReference f967j = new AtomicReference(m);
    public Throwable k;

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(a aVar) {
        a[] aVarArr;
        while (true) {
            AtomicReference atomicReference = this.f967j;
            a[] aVarArr2 = (a[]) atomicReference.get();
            if (aVarArr2 == l || aVarArr2 == (aVarArr = m)) {
                return;
            }
            int length = aVarArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (aVarArr2[i10] == aVar) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length != 1) {
                aVarArr = new a[length - 1];
                System.arraycopy(aVarArr2, 0, aVarArr, 0, i10);
                System.arraycopy(aVarArr2, i10 + 1, aVarArr, i10, (length - i10) - 1);
            }
            while (!atomicReference.compareAndSet(aVarArr2, aVarArr)) {
                if (atomicReference.get() != aVarArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        AtomicReference atomicReference = this.f967j;
        Object obj = atomicReference.get();
        Object obj2 = l;
        if (obj == obj2) {
            return;
        }
        a[] aVarArr = (a[]) atomicReference.getAndSet(obj2);
        for (a aVar : aVarArr) {
            if (!aVar.get()) {
                aVar.f966j.onComplete();
            }
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        i.b(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference = this.f967j;
        Object obj = atomicReference.get();
        Object obj2 = l;
        if (obj == obj2) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.k = th;
        a[] aVarArr = (a[]) atomicReference.getAndSet(obj2);
        for (a aVar : aVarArr) {
            if (aVar.get()) {
                com.bumptech.glide.d.d0(th);
            } else {
                aVar.f966j.onError(th);
            }
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        i.b(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (a aVar : (a[]) this.f967j.get()) {
            if (!aVar.get()) {
                aVar.f966j.onNext(obj);
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (this.f967j.get() == l) {
            bVar.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g8.l
    public final void subscribeActual(r rVar) {
        a aVar = new a(rVar, this);
        rVar.onSubscribe(aVar);
        while (true) {
            AtomicReference atomicReference = this.f967j;
            a[] aVarArr = (a[]) atomicReference.get();
            if (aVarArr == l) {
                Throwable th = this.k;
                if (th != null) {
                    rVar.onError(th);
                    return;
                } else {
                    rVar.onComplete();
                    return;
                }
            }
            int length = aVarArr.length;
            a[] aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
            while (!atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                if (atomicReference.get() != aVarArr) {
                    break;
                }
            }
            if (aVar.get()) {
                d(aVar);
                return;
            }
            return;
        }
    }
}
