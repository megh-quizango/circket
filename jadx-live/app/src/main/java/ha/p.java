package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f2272j;
    public final /* synthetic */ s9.f k;

    public p(j jVar, s9.f fVar) {
        this.f2272j = jVar;
        this.k = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ha.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(ha.k r9, i9.e r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof ha.o
            if (r0 == 0) goto L13
            r0 = r10
            ha.o r0 = (ha.o) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            ha.o r0 = new ha.o
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f2269j
            j9.a r1 = j9.a.f2417j
            int r2 = r0.k
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L50
            if (r2 == r5) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r9 = r0.m
            ia.s r9 = (ia.s) r9
            com.bumptech.glide.d.p0(r10)     // Catch: java.lang.Throwable -> L32
            goto L7c
        L32:
            r10 = move-exception
            goto L86
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            java.lang.Object r9 = r0.m
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            com.bumptech.glide.d.p0(r10)
            goto La0
        L44:
            ha.k r9 = r0.n
            java.lang.Object r2 = r0.m
            ha.p r2 = (ha.p) r2
            com.bumptech.glide.d.p0(r10)     // Catch: java.lang.Throwable -> L4e
            goto L63
        L4e:
            r9 = move-exception
            goto L8c
        L50:
            com.bumptech.glide.d.p0(r10)
            ha.j r10 = r8.f2272j     // Catch: java.lang.Throwable -> L8a
            r0.m = r8     // Catch: java.lang.Throwable -> L8a
            r0.n = r9     // Catch: java.lang.Throwable -> L8a
            r0.k = r5     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r10 = r10.collect(r9, r0)     // Catch: java.lang.Throwable -> L8a
            if (r10 != r1) goto L62
            goto L9f
        L62:
            r2 = r8
        L63:
            ia.s r10 = new ia.s
            i9.j r4 = r0.getContext()
            r10.<init>(r9, r4)
            s9.f r9 = r2.k     // Catch: java.lang.Throwable -> L82
            r0.m = r10     // Catch: java.lang.Throwable -> L82
            r0.n = r6     // Catch: java.lang.Throwable -> L82
            r0.k = r3     // Catch: java.lang.Throwable -> L82
            java.lang.Object r9 = r9.invoke(r10, r6, r0)     // Catch: java.lang.Throwable -> L82
            if (r9 != r1) goto L7b
            goto L9f
        L7b:
            r9 = r10
        L7c:
            r9.releaseIntercepted()
            d9.r0 r9 = d9.r0.f1833a
            return r9
        L82:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L86:
            r9.releaseIntercepted()
            throw r10
        L8a:
            r9 = move-exception
            r2 = r8
        L8c:
            ha.s1 r10 = new ha.s1
            r10.<init>(r9)
            s9.f r2 = r2.k
            r0.m = r9
            r0.n = r6
            r0.k = r4
            java.lang.Object r10 = ha.m.a(r10, r2, r9, r0)
            if (r10 != r1) goto La0
        L9f:
            return r1
        La0:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.p.collect(ha.k, i9.e):java.lang.Object");
    }
}
