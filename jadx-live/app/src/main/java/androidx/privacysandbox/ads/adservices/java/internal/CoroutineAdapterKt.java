package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.media3.exoplayer.analytics.a;
import ea.i0;
import ea.n1;
import kotlin.jvm.internal.s;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class CoroutineAdapterKt {
    public static final <T> f0 asListenableFuture(i0 i0Var, Object obj) {
        s.g(i0Var, "<this>");
        f0 future = CallbackToFutureAdapter.getFuture(new a(12, i0Var, obj));
        s.f(future, "getFuture { completer ->…      }\n        tag\n    }");
        return future;
    }

    public static /* synthetic */ f0 asListenableFuture$default(i0 i0Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return asListenableFuture(i0Var, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object asListenableFuture$lambda$0(i0 this_asListenableFuture, Object obj, CallbackToFutureAdapter.Completer completer) {
        s.g(this_asListenableFuture, "$this_asListenableFuture");
        s.g(completer, "completer");
        ((n1) this_asListenableFuture).c(new CoroutineAdapterKt$asListenableFuture$1$1(completer, this_asListenableFuture));
        return obj;
    }
}
