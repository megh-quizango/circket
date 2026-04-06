package ja;

import ea.w0;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(a0.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b0[] f2421a;

    public final void a(w0.c cVar) {
        cVar.c((w0.d) this);
        b0[] b0VarArr = this.f2421a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (b0VarArr == null) {
            b0VarArr = new b0[4];
            this.f2421a = b0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= b0VarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(b0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            kotlin.jvm.internal.s.f(objArrCopyOf, "copyOf(...)");
            b0VarArr = (b0[]) objArrCopyOf;
            this.f2421a = b0VarArr;
        }
        int i10 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i10 + 1);
        b0VarArr[i10] = cVar;
        cVar.k = i10;
        c(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ja.b0 b(int r9) {
        /*
            r8 = this;
            ja.b0[] r0 = r8.f2421a
            kotlin.jvm.internal.s.d(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = ja.a0.b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L80
            int r2 = r1.get(r8)
            r8.d(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3c
            r4 = r0[r9]
            kotlin.jvm.internal.s.d(r4)
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            r5 = r0[r2]
            kotlin.jvm.internal.s.d(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3c
            r8.d(r9, r2)
            r8.c(r2)
            goto L80
        L3c:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L47
            goto L80
        L47:
            ja.b0[] r5 = r8.f2421a
            kotlin.jvm.internal.s.d(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L67
            r6 = r5[r2]
            kotlin.jvm.internal.s.d(r6)
            java.lang.Comparable r6 = (java.lang.Comparable) r6
            r7 = r5[r4]
            kotlin.jvm.internal.s.d(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L67
            goto L68
        L67:
            r2 = r4
        L68:
            r4 = r5[r9]
            kotlin.jvm.internal.s.d(r4)
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            r5 = r5[r2]
            kotlin.jvm.internal.s.d(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L7b
            goto L80
        L7b:
            r8.d(r9, r2)
            r9 = r2
            goto L3c
        L80:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            kotlin.jvm.internal.s.d(r9)
            r2 = r9
            ea.w0$c r2 = (ea.w0.c) r2
            r4 = 0
            r2.c(r4)
            r2.k = r3
            int r1 = r1.get(r8)
            r0[r1] = r4
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ja.a0.b(int):ja.b0");
    }

    public final void c(int i10) {
        while (i10 > 0) {
            b0[] b0VarArr = this.f2421a;
            kotlin.jvm.internal.s.d(b0VarArr);
            int i11 = (i10 - 1) / 2;
            b0 b0Var = b0VarArr[i11];
            kotlin.jvm.internal.s.d(b0Var);
            b0 b0Var2 = b0VarArr[i10];
            kotlin.jvm.internal.s.d(b0Var2);
            if (((Comparable) b0Var).compareTo(b0Var2) <= 0) {
                return;
            }
            d(i10, i11);
            i10 = i11;
        }
    }

    public final void d(int i10, int i11) {
        b0[] b0VarArr = this.f2421a;
        kotlin.jvm.internal.s.d(b0VarArr);
        b0 b0Var = b0VarArr[i11];
        kotlin.jvm.internal.s.d(b0Var);
        b0 b0Var2 = b0VarArr[i10];
        kotlin.jvm.internal.s.d(b0Var2);
        b0VarArr[i10] = b0Var;
        b0VarArr[i11] = b0Var2;
        ((w0.c) b0Var).k = i10;
        ((w0.c) b0Var2).k = i11;
    }
}
