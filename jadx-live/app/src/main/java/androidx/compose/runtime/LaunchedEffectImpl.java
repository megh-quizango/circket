package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import ea.a0;
import ea.c0;
import ea.f0;
import ea.i1;
import ea.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class LaunchedEffectImpl implements RememberObserver, a0 {
    public static final int $stable = 8;
    private i1 job;
    private final i9.j parentCoroutineContext;
    private final c0 scope;
    private final s9.e task;

    public LaunchedEffectImpl(i9.j jVar, s9.e eVar) {
        this.parentCoroutineContext = jVar;
        this.task = eVar;
        this.scope = com.bumptech.glide.d.b(jVar.plus(jVar.get(CompositionErrorContextImpl.Key) != null ? this : i9.k.f2339j));
    }

    @Override // i9.j
    public <R> R fold(R r10, s9.e eVar) {
        return (R) com.bumptech.glide.d.G(this, r10, eVar);
    }

    @Override // i9.j
    public <E extends i9.h> E get(i9.i iVar) {
        return (E) com.bumptech.glide.d.I(this, iVar);
    }

    @Override // i9.h
    public i9.i getKey() {
        return z.f1973j;
    }

    @Override // ea.a0
    public void handleException(i9.j jVar, Throwable th) throws Throwable {
        CompositionErrorContextImpl compositionErrorContextImpl = (CompositionErrorContextImpl) jVar.get(CompositionErrorContextImpl.Key);
        if (compositionErrorContextImpl != null) {
            compositionErrorContextImpl.attachComposeStackTrace(th, this);
        }
        a0 a0Var = (a0) this.parentCoroutineContext.get(z.f1973j);
        if (a0Var == null) {
            throw th;
        }
        a0Var.handleException(jVar, th);
    }

    @Override // i9.j
    public i9.j minusKey(i9.i iVar) {
        return com.bumptech.glide.d.c0(this, iVar);
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
        i1 i1Var = this.job;
        if (i1Var != null) {
            i1Var.cancel(new LeftCompositionCancellationException());
        }
        this.job = null;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
        i1 i1Var = this.job;
        if (i1Var != null) {
            i1Var.cancel(new LeftCompositionCancellationException());
        }
        this.job = null;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
        i1 i1Var = this.job;
        if (i1Var != null) {
            i1Var.cancel(f0.a("Old job was still running!", null));
        }
        this.job = f0.J(this.scope, null, this.task, 3);
    }

    @Override // i9.j
    public i9.j plus(i9.j jVar) {
        return com.bumptech.glide.d.e0(jVar, this);
    }
}
