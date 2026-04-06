package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionScope;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SharedTransitionScopeImpl$sharedBounds$2$1$1 extends t implements s9.a {
    final /* synthetic */ SharedTransitionScope.SharedContentState $sharedContentState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedTransitionScopeImpl$sharedBounds$2$1$1(SharedTransitionScope.SharedContentState sharedContentState) {
        super(0);
        this.$sharedContentState = sharedContentState;
    }

    @Override // s9.a
    public final Boolean invoke() {
        return Boolean.valueOf(this.$sharedContentState.isMatchFound());
    }
}
