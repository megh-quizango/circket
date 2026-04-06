package androidx.datastore.core;

import d9.r0;
import ea.f0;
import ea.r;
import ea.s;
import k9.e;
import na.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class RunOnce {
    private final na.a runMutex = c.a();
    private final r didRun = f0.b();

    /* JADX INFO: renamed from: androidx.datastore.core.RunOnce$runIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.datastore.core.RunOnce", f = "DataStoreImpl.kt", l = {544, 497}, m = "runIfNeeded")
    public static final class AnonymousClass1 extends k9.c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunOnce.this.runIfNeeded(this);
        }
    }

    public final Object awaitComplete(i9.e<? super r0> eVar) {
        Object objA0 = ((s) this.didRun).a0(eVar);
        return objA0 == j9.a.f2417j ? objA0 : r0.f1833a;
    }

    public abstract Object doRun(i9.e<? super r0> eVar);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runIfNeeded(i9.e<? super d9.r0> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.datastore.core.RunOnce.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.datastore.core.RunOnce$runIfNeeded$1 r0 = (androidx.datastore.core.RunOnce.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.RunOnce$runIfNeeded$1 r0 = new androidx.datastore.core.RunOnce$runIfNeeded$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 2
            r4 = 1
            d9.r0 r5 = d9.r0.f1833a
            r6 = 0
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r1 = r0.L$1
            na.a r1 = (na.a) r1
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.RunOnce r0 = (androidx.datastore.core.RunOnce) r0
            com.bumptech.glide.d.p0(r8)     // Catch: java.lang.Throwable -> L35
            goto L8b
        L35:
            r8 = move-exception
            goto L9b
        L37:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3f:
            java.lang.Object r2 = r0.L$1
            na.a r2 = (na.a) r2
            java.lang.Object r4 = r0.L$0
            androidx.datastore.core.RunOnce r4 = (androidx.datastore.core.RunOnce) r4
            com.bumptech.glide.d.p0(r8)
            r8 = r2
            goto L6c
        L4c:
            com.bumptech.glide.d.p0(r8)
            ea.r r8 = r7.didRun
            ea.n1 r8 = (ea.n1) r8
            boolean r8 = r8.L()
            if (r8 == 0) goto L5a
            return r5
        L5a:
            na.a r8 = r7.runMutex
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            na.b r8 = (na.b) r8
            java.lang.Object r2 = r8.d(r0)
            if (r2 != r1) goto L6b
            goto L88
        L6b:
            r4 = r7
        L6c:
            ea.r r2 = r4.didRun     // Catch: java.lang.Throwable -> L98
            ea.n1 r2 = (ea.n1) r2     // Catch: java.lang.Throwable -> L98
            boolean r2 = r2.L()     // Catch: java.lang.Throwable -> L98
            if (r2 == 0) goto L7c
            na.b r8 = (na.b) r8
            r8.f(r6)
            return r5
        L7c:
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L98
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L98
            r0.label = r3     // Catch: java.lang.Throwable -> L98
            java.lang.Object r0 = r4.doRun(r0)     // Catch: java.lang.Throwable -> L98
            if (r0 != r1) goto L89
        L88:
            return r1
        L89:
            r1 = r8
            r0 = r4
        L8b:
            ea.r r8 = r0.didRun     // Catch: java.lang.Throwable -> L35
            ea.s r8 = (ea.s) r8     // Catch: java.lang.Throwable -> L35
            r8.N(r5)     // Catch: java.lang.Throwable -> L35
            na.b r1 = (na.b) r1
            r1.f(r6)
            return r5
        L98:
            r0 = move-exception
            r1 = r8
            r8 = r0
        L9b:
            na.b r1 = (na.b) r1
            r1.f(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.RunOnce.runIfNeeded(i9.e):java.lang.Object");
    }
}
