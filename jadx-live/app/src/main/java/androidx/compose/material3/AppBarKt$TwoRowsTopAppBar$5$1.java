package androidx.compose.material3;

import d9.r0;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AppBarKt$TwoRowsTopAppBar$5$1 extends t implements s9.a {
    final /* synthetic */ i0 $collapsedHeightPx;
    final /* synthetic */ i0 $expandedHeightPx;
    final /* synthetic */ TopAppBarScrollBehavior $scrollBehavior;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$TwoRowsTopAppBar$5$1(TopAppBarScrollBehavior topAppBarScrollBehavior, i0 i0Var, i0 i0Var2) {
        super(0);
        this.$scrollBehavior = topAppBarScrollBehavior;
        this.$collapsedHeightPx = i0Var;
        this.$expandedHeightPx = i0Var2;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1516invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1516invoke() {
        TopAppBarState state;
        TopAppBarScrollBehavior topAppBarScrollBehavior = this.$scrollBehavior;
        if (s.a((topAppBarScrollBehavior == null || (state = topAppBarScrollBehavior.getState()) == null) ? null : Float.valueOf(state.getHeightOffsetLimit()), this.$collapsedHeightPx.f2475j - this.$expandedHeightPx.f2475j)) {
            return;
        }
        TopAppBarScrollBehavior topAppBarScrollBehavior2 = this.$scrollBehavior;
        TopAppBarState state2 = topAppBarScrollBehavior2 != null ? topAppBarScrollBehavior2.getState() : null;
        if (state2 == null) {
            return;
        }
        state2.setHeightOffsetLimit(this.$collapsedHeightPx.f2475j - this.$expandedHeightPx.f2475j);
    }
}
