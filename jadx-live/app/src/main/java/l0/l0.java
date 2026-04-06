package l0;

import android.os.SystemClock;
import android.util.Log;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 implements j, i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f2512j;
    public final m k;
    public volatile int l;
    public volatile f m;
    public volatile Object n;
    public volatile p0.c0 o;
    public volatile g p;

    public l0(k kVar, m mVar) {
        this.f2512j = kVar;
        this.k = mVar;
    }

    @Override // l0.i
    public final void a(j0.g gVar, Exception exc, com.bumptech.glide.load.data.e eVar, j0.a aVar) {
        this.k.a(gVar, exc, eVar, this.o.c.d());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    @Override // l0.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.n
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L20
            java.lang.Object r0 = r7.n
            r7.n = r1
            boolean r0 = r7.d(r0)     // Catch: java.io.IOException -> L11
            if (r0 != 0) goto L20
            goto L2c
        L11:
            r0 = move-exception
            r3 = 3
            java.lang.String r4 = "SourceGenerator"
            boolean r3 = android.util.Log.isLoggable(r4, r3)
            if (r3 == 0) goto L20
            java.lang.String r3 = "Failed to properly rewind or write data to cache"
            android.util.Log.d(r4, r3, r0)
        L20:
            l0.f r0 = r7.m
            if (r0 == 0) goto L2d
            l0.f r0 = r7.m
            boolean r0 = r0.b()
            if (r0 == 0) goto L2d
        L2c:
            return r2
        L2d:
            r7.m = r1
            r7.o = r1
            r0 = 0
        L32:
            if (r0 != 0) goto L93
            int r1 = r7.l
            l0.k r3 = r7.f2512j
            java.util.ArrayList r3 = r3.b()
            int r3 = r3.size()
            if (r1 >= r3) goto L93
            l0.k r1 = r7.f2512j
            java.util.ArrayList r1 = r1.b()
            int r3 = r7.l
            int r4 = r3 + 1
            r7.l = r4
            java.lang.Object r1 = r1.get(r3)
            p0.c0 r1 = (p0.c0) r1
            r7.o = r1
            p0.c0 r1 = r7.o
            if (r1 == 0) goto L32
            l0.k r1 = r7.f2512j
            l0.p r1 = r1.p
            p0.c0 r3 = r7.o
            com.bumptech.glide.load.data.e r3 = r3.c
            j0.a r3 = r3.d()
            boolean r1 = r1.c(r3)
            if (r1 != 0) goto L7c
            l0.k r1 = r7.f2512j
            p0.c0 r3 = r7.o
            com.bumptech.glide.load.data.e r3 = r3.c
            java.lang.Class r3 = r3.a()
            l0.g0 r1 = r1.c(r3)
            if (r1 == 0) goto L32
        L7c:
            p0.c0 r0 = r7.o
            p0.c0 r1 = r7.o
            com.bumptech.glide.load.data.e r1 = r1.c
            l0.k r3 = r7.f2512j
            com.bumptech.glide.i r3 = r3.o
            d0.c r4 = new d0.c
            r5 = 9
            r6 = 0
            r4.<init>(r5, r7, r6, r0)
            r1.e(r3, r4)
            r0 = r2
            goto L32
        L93:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.l0.b():boolean");
    }

    @Override // l0.i
    public final void c(j0.g gVar, Object obj, com.bumptech.glide.load.data.e eVar, j0.a aVar, j0.g gVar2) {
        this.k.c(gVar, obj, eVar, this.o.c.d(), gVar);
    }

    @Override // l0.j
    public final void cancel() {
        p0.c0 c0Var = this.o;
        if (c0Var != null) {
            c0Var.c.cancel();
        }
    }

    public final boolean d(Object obj) throws Throwable {
        Throwable th;
        int i10 = f1.k.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.g gVarG = this.f2512j.c.a().g(obj);
            Object objA = gVarG.a();
            j0.c cVarD = this.f2512j.d(objA);
            h hVar = new h(cVarD, objA, this.f2512j.f2505i, 0);
            j0.g gVar = this.o.f2785a;
            k kVar = this.f2512j;
            g gVar2 = new g(gVar, kVar.n);
            n0.b bVarA = kVar.h.a();
            bVarA.b(gVar2, hVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + gVar2 + ", data: " + obj + ", encoder: " + cVarD + ", duration: " + f1.k.a(jElapsedRealtimeNanos));
            }
            if (bVarA.a(gVar2) != null) {
                this.p = gVar2;
                this.m = new f(Collections.singletonList(this.o.f2785a), this.f2512j, this);
                this.o.c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.p + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.k.c(this.o.f2785a, gVarG.a(), this.o.c, this.o.c.d(), this.o.f2785a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (z10) {
                    throw th;
                }
                this.o.c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
