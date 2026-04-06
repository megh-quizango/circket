package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.p[] f3448j;
    public final Iterable k;

    public r(g8.p[] pVarArr, Iterable<? extends g8.p> iterable) {
        this.f3448j = pVarArr;
        this.k = iterable;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        int length;
        g8.r rVar2;
        g8.p[] pVarArr = this.f3448j;
        if (pVarArr == null) {
            pVarArr = new g8.p[8];
            try {
                length = 0;
                for (g8.p pVar : this.k) {
                    if (pVar == null) {
                        l8.d.c(new NullPointerException("One of the sources is null"), rVar);
                        return;
                    }
                    if (length == pVarArr.length) {
                        g8.p[] pVarArr2 = new g8.p[(length >> 2) + length];
                        System.arraycopy(pVarArr, 0, pVarArr2, 0, length);
                        pVarArr = pVarArr2;
                    }
                    int i10 = length + 1;
                    pVarArr[length] = pVar;
                    length = i10;
                }
            } catch (Throwable th) {
                ea.f0.b0(th);
                l8.d.c(th, rVar);
                return;
            }
        } else {
            length = pVarArr.length;
        }
        if (length == 0) {
            l8.d.a(rVar);
            return;
        }
        if (length == 1) {
            pVarArr[0].subscribe(rVar);
            return;
        }
        p pVar2 = new p(rVar, length);
        q[] qVarArr = pVar2.k;
        int length2 = qVarArr.length;
        int i11 = 0;
        while (true) {
            rVar2 = pVar2.f3427j;
            if (i11 >= length2) {
                break;
            }
            int i12 = i11 + 1;
            qVarArr[i11] = new q(pVar2, i12, rVar2);
            i11 = i12;
        }
        AtomicInteger atomicInteger = pVar2.l;
        atomicInteger.lazySet(0);
        rVar2.onSubscribe(pVar2);
        for (int i13 = 0; i13 < length2 && atomicInteger.get() == 0; i13++) {
            pVarArr[i13].subscribe(qVarArr[i13]);
        }
    }
}
