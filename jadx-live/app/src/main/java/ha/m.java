package ha;

import ea.a2;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.text.f f2263a = new androidx.compose.ui.text.f(11);
    public static final androidx.compose.ui.text.e b = new androidx.compose.ui.text.e(29);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ha.s1 r4, s9.f r5, java.lang.Throwable r6, k9.c r7) {
        /*
            boolean r0 = r7 instanceof ha.n
            if (r0 == 0) goto L13
            r0 = r7
            ha.n r0 = (ha.n) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ha.n r0 = new ha.n
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.k
            j9.a r1 = j9.a.f2417j
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Throwable r6 = r0.f2267j
            com.bumptech.glide.d.p0(r7)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r4 = move-exception
            goto L44
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            com.bumptech.glide.d.p0(r7)
            r0.f2267j = r6     // Catch: java.lang.Throwable -> L29
            r0.l = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L41
            return r1
        L41:
            d9.r0 r4 = d9.r0.f1833a
            return r4
        L44:
            if (r6 == 0) goto L4b
            if (r6 == r4) goto L4b
            d9.g.a(r4, r6)
        L4b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.m.a(ha.s1, s9.f, java.lang.Throwable, k9.c):java.lang.Object");
    }

    public static final w0 b(v0 v0Var) {
        return new w0(v0Var, null);
    }

    public static j c(j jVar, int i10) {
        ga.a aVar = ga.a.f2184j;
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(a5.a.h(i10, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i10 == -1) {
            aVar = ga.a.k;
            i10 = 0;
        }
        int i11 = i10;
        ga.a aVar2 = aVar;
        if (jVar instanceof ia.o) {
            return ia.c.a((ia.o) jVar, null, i11, aVar2, 1);
        }
        return new ia.h(jVar, null, i11, aVar2, 2, null);
    }

    public static final d d(s9.e eVar) {
        return new d(eVar, null, 0, null, 14, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.Serializable e(ha.j r4, ha.k r5, k9.c r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof ha.u
            if (r0 == 0) goto L13
            r0 = r6
            ha.u r0 = (ha.u) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ha.u r0 = new ha.u
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.k
            j9.a r1 = j9.a.f2417j
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.jvm.internal.l0 r4 = r0.f2286j
            com.bumptech.glide.d.p0(r6)     // Catch: java.lang.Throwable -> L29
            goto L4b
        L29:
            r5 = move-exception
            goto L4f
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            com.bumptech.glide.d.p0(r6)
            kotlin.jvm.internal.l0 r6 = new kotlin.jvm.internal.l0
            r6.<init>()
            ha.w r2 = new ha.w     // Catch: java.lang.Throwable -> L4d
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L4d
            r0.f2286j = r6     // Catch: java.lang.Throwable -> L4d
            r0.l = r3     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: java.lang.Throwable -> L4d
            if (r4 != r1) goto L4b
            return r1
        L4b:
            r4 = 0
            return r4
        L4d:
            r5 = move-exception
            r4 = r6
        L4f:
            java.lang.Object r4 = r4.f2480j
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            if (r4 == 0) goto L5b
            boolean r6 = r4.equals(r5)
            if (r6 != 0) goto L7d
        L5b:
            i9.j r6 = r0.getContext()
            ea.h1 r0 = ea.h1.f1945j
            i9.h r6 = r6.get(r0)
            ea.i1 r6 = (ea.i1) r6
            if (r6 == 0) goto L7e
            boolean r0 = r6.isCancelled()
            if (r0 != 0) goto L70
            goto L7e
        L70:
            java.util.concurrent.CancellationException r6 = r6.d()
            if (r6 == 0) goto L7e
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L7d
            goto L7e
        L7d:
            throw r5
        L7e:
            if (r4 != 0) goto L81
            return r5
        L81:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L89
            d9.g.a(r4, r5)
            throw r4
        L89:
            d9.g.a(r5, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.m.e(ha.j, ha.k, k9.c):java.io.Serializable");
    }

    public static final Object f(j jVar, s9.e eVar, i9.e eVar2) {
        int i10 = h0.f2254a;
        Object objCollect = c(new ia.l(new g0(eVar, null), jVar, null, 0, null, 28, null), 0).collect(ia.q.f2351j, eVar2);
        j9.a aVar = j9.a.f2417j;
        d9.r0 r0Var = d9.r0.f1833a;
        if (objCollect != aVar) {
            objCollect = r0Var;
        }
        return objCollect == aVar ? objCollect : r0Var;
    }

    public static final x g(j jVar) {
        return new x(jVar, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (r2.emit(r10, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0056, B:29:0x006d, B:31:0x0075, B:20:0x0047, B:24:0x0052), top: B:52:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0089 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(ha.k r7, ga.y r8, boolean r9, i9.e r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof ha.l
            if (r0 == 0) goto L13
            r0 = r10
            ha.l r0 = (ha.l) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            ha.l r0 = new ha.l
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.n
            j9.a r1 = j9.a.f2417j
            int r2 = r0.o
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.m
            ga.j r7 = r0.l
            ga.y r8 = r0.k
            ha.k r2 = r0.f2261j
            com.bumptech.glide.d.p0(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L56
        L35:
            r7 = move-exception
            goto L94
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.m
            ga.j r7 = r0.l
            ga.y r8 = r0.k
            ha.k r2 = r0.f2261j
            com.bumptech.glide.d.p0(r10)     // Catch: java.lang.Throwable -> L35
            goto L6d
        L4b:
            com.bumptech.glide.d.p0(r10)
            boolean r10 = r7 instanceof ha.s1
            if (r10 != 0) goto Lab
            ga.j r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L56:
            r0.f2261j = r7     // Catch: java.lang.Throwable -> L35
            r0.k = r8     // Catch: java.lang.Throwable -> L35
            r0.l = r10     // Catch: java.lang.Throwable -> L35
            r0.m = r9     // Catch: java.lang.Throwable -> L35
            r0.o = r5     // Catch: java.lang.Throwable -> L35
            ga.c$a r10 = (ga.c.a) r10     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.a(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L69
            goto L8b
        L69:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L6d:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L8c
            ga.c$a r7 = (ga.c.a) r7     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.f2261j = r2     // Catch: java.lang.Throwable -> L35
            r0.k = r8     // Catch: java.lang.Throwable -> L35
            r0.l = r7     // Catch: java.lang.Throwable -> L35
            r0.m = r9     // Catch: java.lang.Throwable -> L35
            r0.o = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
        L8b:
            return r1
        L8c:
            if (r9 == 0) goto L91
            r8.cancel(r3)
        L91:
            d9.r0 r7 = d9.r0.f1833a
            return r7
        L94:
            throw r7     // Catch: java.lang.Throwable -> L95
        L95:
            r10 = move-exception
            if (r9 == 0) goto Laa
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9f
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9f:
            if (r3 != 0) goto La7
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            java.util.concurrent.CancellationException r3 = ea.f0.a(r9, r7)
        La7:
            r8.cancel(r3)
        Laa:
            throw r10
        Lab:
            ha.s1 r7 = (ha.s1) r7
            java.lang.Throwable r7 = r7.f2283j
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.m.h(ha.k, ga.y, boolean, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(ha.j r4, k9.c r5) {
        /*
            boolean r0 = r5 instanceof ha.l0
            if (r0 == 0) goto L13
            r0 = r5
            ha.l0 r0 = (ha.l0) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ha.l0 r0 = new ha.l0
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.l
            j9.a r1 = j9.a.f2417j
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            ha.i0 r4 = r0.k
            kotlin.jvm.internal.l0 r0 = r0.f2262j
            com.bumptech.glide.d.p0(r5)     // Catch: ia.a -> L2b
            goto L5d
        L2b:
            r5 = move-exception
            goto L59
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            com.bumptech.glide.d.p0(r5)
            kotlin.jvm.internal.l0 r5 = new kotlin.jvm.internal.l0
            r5.<init>()
            ja.x r2 = ia.r.f2352a
            r5.f2480j = r2
            ha.i0 r2 = new ha.i0
            r2.<init>(r5)
            r0.f2262j = r5     // Catch: ia.a -> L55
            r0.k = r2     // Catch: ia.a -> L55
            r0.m = r3     // Catch: ia.a -> L55
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: ia.a -> L55
            if (r4 != r1) goto L53
            return r1
        L53:
            r0 = r5
            goto L5d
        L55:
            r4 = move-exception
            r0 = r5
            r5 = r4
            r4 = r2
        L59:
            java.lang.Object r1 = r5.f2341j
            if (r1 != r4) goto L6c
        L5d:
            java.lang.Object r4 = r0.f2480j
            ja.x r5 = ia.r.f2352a
            if (r4 == r5) goto L64
            return r4
        L64:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "Expected at least one element"
            r4.<init>(r5)
            throw r4
        L6c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.m.i(ha.j, k9.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [s9.e] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ha.j] */
    /* JADX WARN: Type inference failed for: r6v0, types: [s9.e] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(ha.j r5, s9.e r6, i9.e r7) {
        /*
            boolean r0 = r7 instanceof ha.m0
            if (r0 == 0) goto L13
            r0 = r7
            ha.m0 r0 = (ha.m0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            ha.m0 r0 = new ha.m0
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.m
            j9.a r1 = j9.a.f2417j
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            ha.k0 r5 = r0.l
            kotlin.jvm.internal.l0 r6 = r0.k
            k9.j r0 = r0.f2264j
            s9.e r0 = (s9.e) r0
            com.bumptech.glide.d.p0(r7)     // Catch: ia.a -> L2f
            goto L68
        L2f:
            r7 = move-exception
            goto L64
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            com.bumptech.glide.d.p0(r7)
            kotlin.jvm.internal.l0 r7 = new kotlin.jvm.internal.l0
            r7.<init>()
            ja.x r2 = ia.r.f2352a
            r7.f2480j = r2
            ha.k0 r2 = new ha.k0
            r2.<init>(r6, r7)
            r4 = r6
            k9.j r4 = (k9.j) r4     // Catch: ia.a -> L5f
            r0.f2264j = r4     // Catch: ia.a -> L5f
            r0.k = r7     // Catch: ia.a -> L5f
            r0.l = r2     // Catch: ia.a -> L5f
            r0.n = r3     // Catch: ia.a -> L5f
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: ia.a -> L5f
            if (r5 != r1) goto L5c
            return r1
        L5c:
            r0 = r6
            r6 = r7
            goto L68
        L5f:
            r5 = move-exception
            r0 = r6
            r6 = r7
            r7 = r5
            r5 = r2
        L64:
            java.lang.Object r1 = r7.f2341j
            if (r1 != r5) goto L83
        L68:
            java.lang.Object r5 = r6.f2480j
            ja.x r6 = ia.r.f2352a
            if (r5 == r6) goto L6f
            return r5
        L6f:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Expected at least one element matching the predicate "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L83:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.m.j(ha.j, s9.e, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k(ha.j r4, k9.c r5) {
        /*
            boolean r0 = r5 instanceof ha.o0
            if (r0 == 0) goto L13
            r0 = r5
            ha.o0 r0 = (ha.o0) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ha.o0 r0 = new ha.o0
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.l
            j9.a r1 = j9.a.f2417j
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            ha.n0 r4 = r0.k
            kotlin.jvm.internal.l0 r0 = r0.f2270j
            com.bumptech.glide.d.p0(r5)     // Catch: ia.a -> L2b
            goto L59
        L2b:
            r5 = move-exception
            goto L55
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            com.bumptech.glide.d.p0(r5)
            kotlin.jvm.internal.l0 r5 = new kotlin.jvm.internal.l0
            r5.<init>()
            ha.n0 r2 = new ha.n0
            r2.<init>(r5)
            r0.f2270j = r5     // Catch: ia.a -> L51
            r0.k = r2     // Catch: ia.a -> L51
            r0.m = r3     // Catch: ia.a -> L51
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: ia.a -> L51
            if (r4 != r1) goto L4f
            return r1
        L4f:
            r0 = r5
            goto L59
        L51:
            r4 = move-exception
            r0 = r5
            r5 = r4
            r4 = r2
        L55:
            java.lang.Object r1 = r5.f2341j
            if (r1 != r4) goto L5c
        L59:
            java.lang.Object r4 = r0.f2480j
            return r4
        L5c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.m.k(ha.j, k9.c):java.lang.Object");
    }

    public static final w0 l(x0 x0Var, ja.c cVar, k1 k1Var, Float f) {
        ga.h.f2203i.getClass();
        int i10 = ga.g.b;
        if (1 >= i10) {
            i10 = 1;
        }
        d1 d1Var = new d1(x0Var, i10 - 1, ga.a.f2184j, i9.k.f2339j);
        n1 n1VarA = o1.a(f);
        f1.f2250a.getClass();
        ea.d0 d0Var = k1Var.equals(e1.b) ? ea.d0.f1934j : ea.d0.m;
        q0 q0Var = new q0(k1Var, d1Var.f2246a, n1VarA, f, null);
        i9.j jVarB = ea.x.b(cVar, d1Var.b);
        ea.a q1Var = d0Var == ea.d0.k ? new ea.q1(jVarB, q0Var) : new a2(jVarB, true);
        q1Var.c0(d0Var, q1Var, q0Var);
        return new w0(n1VarA, q1Var);
    }
}
