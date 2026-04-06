package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import ea.c0;
import ea.f0;
import ea.h1;
import ea.i1;
import ea.k1;
import ea.z;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class RememberedCoroutineScope implements c0, RememberObserver {
    private volatile i9.j _coroutineContext;
    private final Object lock = this;
    private final i9.j overlayContext;
    private final i9.j parentContext;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    public static final i9.j CancelledCoroutineContext = new CancelledCoroutineContext();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        private Companion() {
        }
    }

    public RememberedCoroutineScope(i9.j jVar, i9.j jVar2) {
        this.parentContext = jVar;
        this.overlayContext = jVar2;
    }

    public final void cancelIfCreated() {
        synchronized (this.lock) {
            try {
                i9.j jVar = this._coroutineContext;
                if (jVar == null) {
                    this._coroutineContext = CancelledCoroutineContext;
                } else {
                    f0.k(jVar, new ForgottenCoroutineScopeException());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // ea.c0
    public i9.j getCoroutineContext() {
        i9.j jVarPlus;
        i9.j jVar = this._coroutineContext;
        if (jVar == null || jVar == CancelledCoroutineContext) {
            CompositionErrorContextImpl compositionErrorContextImpl = (CompositionErrorContextImpl) this.parentContext.get(CompositionErrorContextImpl.Key);
            i9.j rememberedCoroutineScope$special$$inlined$CoroutineExceptionHandler$1 = compositionErrorContextImpl != null ? new RememberedCoroutineScope$special$$inlined$CoroutineExceptionHandler$1(z.f1973j, compositionErrorContextImpl, this) : i9.k.f2339j;
            synchronized (this.lock) {
                try {
                    jVarPlus = this._coroutineContext;
                    if (jVarPlus == null) {
                        i9.j jVar2 = this.parentContext;
                        jVarPlus = jVar2.plus(new k1((i1) jVar2.get(h1.f1945j))).plus(this.overlayContext).plus(rememberedCoroutineScope$special$$inlined$CoroutineExceptionHandler$1);
                    } else if (jVarPlus == CancelledCoroutineContext) {
                        i9.j jVar3 = this.parentContext;
                        k1 k1Var = new k1((i1) jVar3.get(h1.f1945j));
                        k1Var.v(new ForgottenCoroutineScopeException());
                        jVarPlus = jVar3.plus(k1Var).plus(this.overlayContext).plus(rememberedCoroutineScope$special$$inlined$CoroutineExceptionHandler$1);
                    }
                    this._coroutineContext = jVarPlus;
                } catch (Throwable th) {
                    throw th;
                }
            }
            jVar = jVarPlus;
        }
        s.d(jVar);
        return jVar;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
        cancelIfCreated();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
        cancelIfCreated();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
    }
}
