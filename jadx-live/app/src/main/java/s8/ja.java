package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ja extends AtomicInteger implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3366j;
    public final k8.n k;
    public final ka[] l;
    public final AtomicReferenceArray m;
    public final AtomicReference n;
    public final x8.c o;
    public volatile boolean p;

    public ja(g8.r rVar, k8.n nVar, int i10) {
        this.f3366j = rVar;
        this.k = nVar;
        ka[] kaVarArr = new ka[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            kaVarArr[i11] = new ka(this, i11);
        }
        this.l = kaVarArr;
        this.m = new AtomicReferenceArray(i10);
        this.n = new AtomicReference();
        this.o = new x8.c();
    }

    public final void a(int i10) {
        int i11 = 0;
        while (true) {
            ka[] kaVarArr = this.l;
            if (i11 >= kaVarArr.length) {
                return;
            }
            if (i11 != i10) {
                ka kaVar = kaVarArr[i11];
                kaVar.getClass();
                l8.c.a(kaVar);
            }
            i11++;
        }
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.n);
        for (ka kaVar : this.l) {
            kaVar.getClass();
            l8.c.a(kaVar);
        }
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.p) {
            return;
        }
        this.p = true;
        a(-1);
        p9.a.B(this.f3366j, this, this.o);
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.p) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.p = true;
        a(-1);
        p9.a.C(this.f3366j, th, this, this.o);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.p) {
            return;
        }
        AtomicReferenceArray atomicReferenceArray = this.m;
        int length = atomicReferenceArray.length();
        Object[] objArr = new Object[length + 1];
        int i10 = 0;
        objArr[0] = obj;
        while (i10 < length) {
            Object obj2 = atomicReferenceArray.get(i10);
            if (obj2 == null) {
                return;
            }
            i10++;
            objArr[i10] = obj2;
        }
        try {
            Object objApply = this.k.apply(objArr);
            m8.i.b(objApply, "combiner returned a null value");
            p9.a.D(this.f3366j, objApply, this, this.o);
        } catch (Throwable th) {
            ea.f0.b0(th);
            dispose();
            onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this.n, bVar);
    }
}
