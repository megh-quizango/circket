package ja;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f2428a = new x("UNDEFINED");
    public static final x b = new x("REUSABLE_CLAIMED");

    /* JADX WARN: Removed duplicated region for block: B:30:0x008a A[Catch: all -> 0x006b, DONT_GENERATE, TryCatch #2 {all -> 0x006b, blocks: (B:16:0x004b, B:18:0x0059, B:20:0x005f, B:31:0x008d, B:23:0x006d, B:25:0x007b, B:28:0x0084, B:30:0x008a, B:36:0x009a, B:39:0x00a3, B:38:0x00a0, B:26:0x007f), top: B:52:0x004b, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(i9.e r10, java.lang.Object r11) {
        /*
            boolean r0 = r10 instanceof ja.f
            if (r0 == 0) goto Lae
            ja.f r10 = (ja.f) r10
            ea.y r0 = r10.m
            i9.e r1 = r10.n
            java.lang.Throwable r2 = d9.u.a(r11)
            r3 = 0
            if (r2 != 0) goto L13
            r4 = r11
            goto L1a
        L13:
            ea.v r4 = new ea.v
            r5 = 0
            r6 = 2
            r4.<init>(r2, r5, r6, r3)
        L1a:
            i9.j r2 = r1.getContext()
            boolean r2 = r0.isDispatchNeeded(r2)
            r5 = 1
            if (r2 == 0) goto L31
            r10.o = r4
            r10.l = r5
            i9.j r11 = r1.getContext()
            r0.dispatch(r11, r10)
            return
        L31:
            ea.v0 r0 = ea.d2.a()
            long r6 = r0.f1970j
            r8 = 4294967296(0x100000000, double:2.121995791E-314)
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 < 0) goto L48
            r10.o = r4
            r10.l = r5
            r0.h(r10)
            goto La8
        L48:
            r0.k(r5)
            i9.j r2 = r1.getContext()     // Catch: java.lang.Throwable -> L6b
            ea.h1 r4 = ea.h1.f1945j     // Catch: java.lang.Throwable -> L6b
            i9.h r2 = r2.get(r4)     // Catch: java.lang.Throwable -> L6b
            ea.i1 r2 = (ea.i1) r2     // Catch: java.lang.Throwable -> L6b
            if (r2 == 0) goto L6d
            boolean r4 = r2.isActive()     // Catch: java.lang.Throwable -> L6b
            if (r4 != 0) goto L6d
            java.util.concurrent.CancellationException r11 = r2.d()     // Catch: java.lang.Throwable -> L6b
            d9.t r11 = com.bumptech.glide.d.D(r11)     // Catch: java.lang.Throwable -> L6b
            r10.resumeWith(r11)     // Catch: java.lang.Throwable -> L6b
            goto L8d
        L6b:
            r11 = move-exception
            goto La4
        L6d:
            java.lang.Object r2 = r10.p     // Catch: java.lang.Throwable -> L6b
            i9.j r4 = r1.getContext()     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r2 = ja.z.c(r4, r2)     // Catch: java.lang.Throwable -> L6b
            ja.x r6 = ja.z.f2442a     // Catch: java.lang.Throwable -> L6b
            if (r2 == r6) goto L7f
            ea.j2 r3 = ea.x.c(r1, r4, r2)     // Catch: java.lang.Throwable -> L6b
        L7f:
            r1.resumeWith(r11)     // Catch: java.lang.Throwable -> L97
            if (r3 == 0) goto L8a
            boolean r11 = r3.d0()     // Catch: java.lang.Throwable -> L6b
            if (r11 == 0) goto L8d
        L8a:
            ja.z.a(r4, r2)     // Catch: java.lang.Throwable -> L6b
        L8d:
            boolean r11 = r0.m()     // Catch: java.lang.Throwable -> L6b
            if (r11 != 0) goto L8d
        L93:
            r0.g(r5)
            goto La8
        L97:
            r11 = move-exception
            if (r3 == 0) goto La0
            boolean r1 = r3.d0()     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto La3
        La0:
            ja.z.a(r4, r2)     // Catch: java.lang.Throwable -> L6b
        La3:
            throw r11     // Catch: java.lang.Throwable -> L6b
        La4:
            r10.f(r11)     // Catch: java.lang.Throwable -> La9
            goto L93
        La8:
            return
        La9:
            r10 = move-exception
            r0.g(r5)
            throw r10
        Lae:
            r10.resumeWith(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ja.g.a(i9.e, java.lang.Object):void");
    }
}
