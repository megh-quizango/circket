package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import ea.c0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class CompositionScopedCoroutineScopeCanceller implements RememberObserver {
    public static final int $stable = 8;
    private final c0 coroutineScope;

    public CompositionScopedCoroutineScopeCanceller(c0 c0Var) {
        this.coroutineScope = c0Var;
    }

    public final c0 getCoroutineScope() {
        return this.coroutineScope;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
        c0 c0Var = this.coroutineScope;
        if (c0Var instanceof RememberedCoroutineScope) {
            ((RememberedCoroutineScope) c0Var).cancelIfCreated();
        } else {
            com.bumptech.glide.d.k(c0Var, new LeftCompositionCancellationException());
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
        c0 c0Var = this.coroutineScope;
        if (c0Var instanceof RememberedCoroutineScope) {
            ((RememberedCoroutineScope) c0Var).cancelIfCreated();
        } else {
            com.bumptech.glide.d.k(c0Var, new LeftCompositionCancellationException());
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
    }
}
