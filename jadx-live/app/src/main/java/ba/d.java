package ba;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements Iterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f905j = -1;
    public int k;
    public int l;
    public y9.f m;
    public int n;
    public final /* synthetic */ e o;

    public d(e eVar) {
        this.o = eVar;
        int iC = y9.h.c(eVar.b, 0, eVar.f906a.length());
        this.k = iC;
        this.l = iC;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r7 = this;
            int r0 = r7.l
            r1 = 0
            if (r0 >= 0) goto Lb
            r7.f905j = r1
            r0 = 0
            r7.m = r0
            return
        Lb:
            ba.e r2 = r7.o
            int r3 = r2.c
            r4 = -1
            r5 = 1
            if (r3 <= 0) goto L1a
            int r6 = r7.n
            int r6 = r6 + r5
            r7.n = r6
            if (r6 >= r3) goto L22
        L1a:
            java.lang.CharSequence r3 = r2.f906a
            int r3 = r3.length()
            if (r0 <= r3) goto L34
        L22:
            y9.f r0 = new y9.f
            int r1 = r7.k
            java.lang.CharSequence r2 = r2.f906a
            int r2 = ba.a0.w(r2)
            r0.<init>(r1, r2)
            r7.m = r0
            r7.l = r4
            goto L79
        L34:
            s9.e r0 = r2.d
            java.lang.CharSequence r3 = r2.f906a
            int r6 = r7.l
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.invoke(r3, r6)
            d9.q r0 = (d9.q) r0
            if (r0 != 0) goto L58
            y9.f r0 = new y9.f
            int r1 = r7.k
            java.lang.CharSequence r2 = r2.f906a
            int r2 = ba.a0.w(r2)
            r0.<init>(r1, r2)
            r7.m = r0
            r7.l = r4
            goto L79
        L58:
            java.lang.Object r2 = r0.f1832j
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.k
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r7.k
            y9.f r3 = y9.h.h(r3, r2)
            r7.m = r3
            int r2 = r2 + r0
            r7.k = r2
            if (r0 != 0) goto L76
            r1 = r5
        L76:
            int r2 = r2 + r1
            r7.l = r2
        L79:
            r7.f905j = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ba.d.a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f905j == -1) {
            a();
        }
        return this.f905j == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f905j == -1) {
            a();
        }
        if (this.f905j == 0) {
            throw new NoSuchElementException();
        }
        y9.f fVar = this.m;
        kotlin.jvm.internal.s.e(fVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.m = null;
        this.f905j = -1;
        return fVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
