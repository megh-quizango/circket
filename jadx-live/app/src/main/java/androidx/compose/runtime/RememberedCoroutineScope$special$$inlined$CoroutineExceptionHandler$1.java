package androidx.compose.runtime;

import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import ea.a0;
import ea.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RememberedCoroutineScope$special$$inlined$CoroutineExceptionHandler$1 extends i9.a implements a0 {
    final /* synthetic */ CompositionErrorContextImpl $traceContext$inlined;
    final /* synthetic */ RememberedCoroutineScope this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RememberedCoroutineScope$special$$inlined$CoroutineExceptionHandler$1(z zVar, CompositionErrorContextImpl compositionErrorContextImpl, RememberedCoroutineScope rememberedCoroutineScope) {
        super(zVar);
        this.$traceContext$inlined = compositionErrorContextImpl;
        this.this$0 = rememberedCoroutineScope;
    }

    @Override // ea.a0
    public void handleException(i9.j jVar, Throwable th) throws Throwable {
        this.$traceContext$inlined.attachComposeStackTrace(th, this.this$0);
        i9.j jVar2 = this.this$0.overlayContext;
        z zVar = z.f1973j;
        a0 a0Var = (a0) jVar2.get(zVar);
        if (a0Var != null) {
            a0Var.handleException(jVar, th);
            return;
        }
        a0 a0Var2 = (a0) this.this$0.parentContext.get(zVar);
        if (a0Var2 == null) {
            throw th;
        }
        a0Var2.handleException(jVar, th);
    }
}
