package s8;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class la extends a {
    public final g8.p[] k;
    public final Iterable l;
    public final k8.n m;

    public la(g8.p pVar, g8.p[] pVarArr, k8.n nVar) {
        super(pVar);
        this.k = pVarArr;
        this.l = null;
        this.m = nVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        int length;
        g8.p[] pVarArr = this.k;
        if (pVarArr == null) {
            pVarArr = new g8.p[8];
            try {
                length = 0;
                for (g8.p pVar : this.l) {
                    if (length == pVarArr.length) {
                        pVarArr = (g8.p[]) Arrays.copyOf(pVarArr, (length >> 1) + length);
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
            new t4((g8.p) this.f3248j, new o3.x(this, 9)).subscribeActual(rVar);
            return;
        }
        ja jaVar = new ja(rVar, this.m, length);
        rVar.onSubscribe(jaVar);
        ka[] kaVarArr = jaVar.l;
        AtomicReference atomicReference = jaVar.n;
        for (int i11 = 0; i11 < length && !l8.c.b((i8.b) atomicReference.get()) && !jaVar.p; i11++) {
            pVarArr[i11].subscribe(kaVarArr[i11]);
        }
        ((g8.p) this.f3248j).subscribe(jaVar);
    }

    public la(g8.p pVar, Iterable<? extends g8.p> iterable, k8.n nVar) {
        super(pVar);
        this.k = null;
        this.l = iterable;
        this.m = nVar;
    }
}
