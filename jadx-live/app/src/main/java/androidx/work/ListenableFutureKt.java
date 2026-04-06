package androidx.work;

import androidx.annotation.RestrictTo;
import ea.k;
import i9.e;
import j9.a;
import j9.f;
import java.util.concurrent.ExecutionException;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class ListenableFutureKt {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final <R> Object await(f0 f0Var, e<? super R> eVar) throws Throwable {
        if (f0Var.isDone()) {
            try {
                return f0Var.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        }
        k kVar = new k(f.b(eVar), 1);
        kVar.u();
        f0Var.addListener(new ListenableFutureKt$await$2$1(kVar, f0Var), DirectExecutor.INSTANCE);
        kVar.q(new ListenableFutureKt$await$2$2(f0Var));
        Object objT = kVar.t();
        a aVar = a.f2417j;
        return objT;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    private static final <R> Object await$$forInline(f0 f0Var, e<? super R> eVar) throws Throwable {
        if (f0Var.isDone()) {
            try {
                return f0Var.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw e;
            }
        }
        k kVar = new k(f.b(eVar), 1);
        kVar.u();
        f0Var.addListener(new ListenableFutureKt$await$2$1(kVar, f0Var), DirectExecutor.INSTANCE);
        kVar.q(new ListenableFutureKt$await$2$2(f0Var));
        Object objT = kVar.t();
        a aVar = a.f2417j;
        return objT;
    }
}
