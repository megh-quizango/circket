package androidx.work;

import androidx.work.Operation;
import ea.k;
import j9.a;
import j9.f;
import java.util.concurrent.ExecutionException;
import k9.c;
import k9.e;
import kotlin.jvm.internal.s;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class OperationKt {

    /* JADX INFO: renamed from: androidx.work.OperationKt$await$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.work.OperationKt", f = "Operation.kt", l = {39}, m = "await")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OperationKt.await(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object await(androidx.work.Operation r4, i9.e<? super androidx.work.Operation.State.SUCCESS> r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof androidx.work.OperationKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            androidx.work.OperationKt$await$1 r0 = (androidx.work.OperationKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.work.OperationKt$await$1 r0 = new androidx.work.OperationKt$await$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r4 = r0.L$0
            u3.f0 r4 = (u3.f0) r4
            com.bumptech.glide.d.p0(r5)
            goto L7d
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            com.bumptech.glide.d.p0(r5)
            u3.f0 r4 = r4.getResult()
            java.lang.String r5 = "result"
            kotlin.jvm.internal.s.f(r4, r5)
            boolean r5 = r4.isDone()
            if (r5 == 0) goto L54
            java.lang.Object r4 = r4.get()     // Catch: java.util.concurrent.ExecutionException -> L4a
            goto L7e
        L4a:
            r4 = move-exception
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L52
            goto L53
        L52:
            r4 = r5
        L53:
            throw r4
        L54:
            r0.L$0 = r4
            r0.label = r3
            ea.k r5 = new ea.k
            i9.e r0 = j9.f.b(r0)
            r5.<init>(r0, r3)
            r5.u()
            androidx.work.ListenableFutureKt$await$2$1 r0 = new androidx.work.ListenableFutureKt$await$2$1
            r0.<init>(r5, r4)
            androidx.work.DirectExecutor r2 = androidx.work.DirectExecutor.INSTANCE
            r4.addListener(r0, r2)
            androidx.work.ListenableFutureKt$await$2$2 r0 = new androidx.work.ListenableFutureKt$await$2$2
            r0.<init>(r4)
            r5.q(r0)
            java.lang.Object r5 = r5.t()
            if (r5 != r1) goto L7d
            return r1
        L7d:
            r4 = r5
        L7e:
            java.lang.String r5 = "result.await()"
            kotlin.jvm.internal.s.f(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.OperationKt.await(androidx.work.Operation, i9.e):java.lang.Object");
    }

    private static final Object await$$forInline(Operation operation, i9.e<? super Operation.State.SUCCESS> eVar) throws Throwable {
        Object objT;
        f0 result = operation.getResult();
        s.f(result, "result");
        if (result.isDone()) {
            try {
                objT = result.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw e;
            }
        } else {
            k kVar = new k(f.b(eVar), 1);
            kVar.u();
            result.addListener(new ListenableFutureKt$await$2$1(kVar, result), DirectExecutor.INSTANCE);
            kVar.q(new ListenableFutureKt$await$2$2(result));
            objT = kVar.t();
            a aVar = a.f2417j;
        }
        s.f(objT, "result.await()");
        return objT;
    }
}
