package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends AtomicReference implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s0 f3449j;
    public final int k;

    public r0(s0 s0Var, int i10) {
        this.f3449j = s0Var;
        this.k = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001f A[Catch: all -> 0x000b, TryCatch #0 {all -> 0x000b, blocks: (B:4:0x0005, B:6:0x0009, B:10:0x000d, B:15:0x0017, B:18:0x0021, B:17:0x001f), top: B:25:0x0005 }] */
    @Override // g8.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onComplete() {
        /*
            r5 = this;
            s8.s0 r0 = r5.f3449j
            int r1 = r5.k
            monitor-enter(r0)
            java.lang.Object[] r2 = r0.m     // Catch: java.lang.Throwable -> Lb
            if (r2 != 0) goto Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r1 = move-exception
            goto L2b
        Ld:
            r1 = r2[r1]     // Catch: java.lang.Throwable -> Lb
            r3 = 1
            if (r1 != 0) goto L14
            r1 = r3
            goto L15
        L14:
            r1 = 0
        L15:
            if (r1 != 0) goto L1f
            int r4 = r0.f3464t     // Catch: java.lang.Throwable -> Lb
            int r4 = r4 + r3
            r0.f3464t = r4     // Catch: java.lang.Throwable -> Lb
            int r2 = r2.length     // Catch: java.lang.Throwable -> Lb
            if (r4 != r2) goto L21
        L1f:
            r0.f3461q = r3     // Catch: java.lang.Throwable -> Lb
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto L27
            r0.a()
        L27:
            r0.c()
            return
        L2b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.r0.onComplete():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002e A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0015, B:9:0x0019, B:13:0x001d, B:18:0x0026, B:21:0x0030, B:20:0x002e), top: B:31:0x0015 }] */
    @Override // g8.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onError(java.lang.Throwable r5) {
        /*
            r4 = this;
            s8.s0 r0 = r4.f3449j
            int r1 = r4.k
            x8.c r2 = r0.f3462r
            r2.getClass()
            boolean r2 = x8.h.a(r2, r5)
            if (r2 == 0) goto L3e
            boolean r5 = r0.o
            r2 = 1
            if (r5 == 0) goto L35
            monitor-enter(r0)
            java.lang.Object[] r5 = r0.m     // Catch: java.lang.Throwable -> L1b
            if (r5 != 0) goto L1d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            return
        L1b:
            r5 = move-exception
            goto L33
        L1d:
            r1 = r5[r1]     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L23
            r1 = r2
            goto L24
        L23:
            r1 = 0
        L24:
            if (r1 != 0) goto L2e
            int r3 = r0.f3464t     // Catch: java.lang.Throwable -> L1b
            int r3 = r3 + r2
            r0.f3464t = r3     // Catch: java.lang.Throwable -> L1b
            int r5 = r5.length     // Catch: java.lang.Throwable -> L1b
            if (r3 != r5) goto L30
        L2e:
            r0.f3461q = r2     // Catch: java.lang.Throwable -> L1b
        L30:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            r2 = r1
            goto L35
        L33:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r5
        L35:
            if (r2 == 0) goto L3a
            r0.a()
        L3a:
            r0.c()
            return
        L3e:
            com.bumptech.glide.d.d0(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.r0.onError(java.lang.Throwable):void");
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        boolean z10;
        s0 s0Var = this.f3449j;
        int i10 = this.k;
        synchronized (s0Var) {
            try {
                Object[] objArr = s0Var.m;
                if (objArr == null) {
                    return;
                }
                Object obj2 = objArr[i10];
                int i11 = s0Var.f3463s;
                if (obj2 == null) {
                    i11++;
                    s0Var.f3463s = i11;
                }
                objArr[i10] = obj;
                if (i11 == objArr.length) {
                    s0Var.n.offer(objArr.clone());
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    s0Var.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }
}
