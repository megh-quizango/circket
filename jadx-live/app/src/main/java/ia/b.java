package ia;

import d9.r0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d[] f2342j;
    public int k;
    public int l;
    public x m;

    public final d d() {
        d dVarE;
        x xVar;
        synchronized (this) {
            try {
                d[] dVarArrF = this.f2342j;
                if (dVarArrF == null) {
                    dVarArrF = f();
                    this.f2342j = dVarArrF;
                } else if (this.k >= dVarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrF, dVarArrF.length * 2);
                    kotlin.jvm.internal.s.f(objArrCopyOf, "copyOf(...)");
                    this.f2342j = (d[]) objArrCopyOf;
                    dVarArrF = (d[]) objArrCopyOf;
                }
                int i10 = this.l;
                do {
                    dVarE = dVarArrF[i10];
                    if (dVarE == null) {
                        dVarE = e();
                        dVarArrF[i10] = dVarE;
                    }
                    i10++;
                    if (i10 >= dVarArrF.length) {
                        i10 = 0;
                    }
                } while (!dVarE.a(this));
                this.l = i10;
                this.k++;
                xVar = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (xVar != null) {
            xVar.w(1);
        }
        return dVarE;
    }

    public abstract d e();

    public abstract d[] f();

    public final void g(d dVar) {
        x xVar;
        int i10;
        i9.e[] eVarArrB;
        synchronized (this) {
            try {
                int i11 = this.k - 1;
                this.k = i11;
                xVar = this.m;
                if (i11 == 0) {
                    this.l = 0;
                }
                kotlin.jvm.internal.s.e(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                eVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (i9.e eVar : eVarArrB) {
            if (eVar != null) {
                int i12 = d9.u.f1836j;
                eVar.resumeWith(r0.f1833a);
            }
        }
        if (xVar != null) {
            xVar.w(-1);
        }
    }

    public final x h() {
        x xVar;
        synchronized (this) {
            xVar = this.m;
            if (xVar == null) {
                xVar = new x(this.k);
                this.m = xVar;
            }
        }
        return xVar;
    }
}
