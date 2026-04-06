package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class e1 extends m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g2 f2835a;
    public boolean b;

    public e1(int i10) {
        this.b = false;
        g2 g2Var = new g2();
        g2Var.d(i10);
        this.f2835a = g2Var;
    }

    @Override // p3.m0
    public final m0 a(Object obj) {
        c(1, obj);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003c -> B:9:0x001e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(int r8, java.lang.Object r9) {
        /*
            r7 = this;
            p3.g2 r0 = r7.f2835a
            java.util.Objects.requireNonNull(r0)
            if (r8 != 0) goto L8
            return
        L8:
            boolean r0 = r7.b
            r1 = 0
            if (r0 == 0) goto L41
            p3.g2 r0 = new p3.g2
            p3.g2 r2 = r7.f2835a
            r0.<init>()
            int r3 = r2.c
            r0.d(r3)
            int r3 = r2.c
            r4 = -1
            if (r3 != 0) goto L20
        L1e:
            r3 = r4
            goto L21
        L20:
            r3 = r1
        L21:
            if (r3 == r4) goto L3f
            int r5 = r2.c
            com.bumptech.glide.d.t(r3, r5)
            java.lang.Object[] r5 = r2.f2841a
            r5 = r5[r3]
            int r6 = r2.c
            com.bumptech.glide.d.t(r3, r6)
            int[] r6 = r2.b
            r6 = r6[r3]
            r0.e(r5, r6)
            int r3 = r3 + 1
            int r5 = r2.c
            if (r3 >= r5) goto L1e
            goto L21
        L3f:
            r7.f2835a = r0
        L41:
            r7.b = r1
            r9.getClass()
            p3.g2 r0 = r7.f2835a
            int r1 = r0.b(r9)
            int r1 = r1 + r8
            r0.e(r9, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.e1.c(int, java.lang.Object):void");
    }

    public e1() {
        this(4);
    }
}
