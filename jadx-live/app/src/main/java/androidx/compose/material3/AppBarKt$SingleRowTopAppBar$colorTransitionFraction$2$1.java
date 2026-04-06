package androidx.compose.material3;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AppBarKt$SingleRowTopAppBar$colorTransitionFraction$2$1 extends t implements s9.a {
    final /* synthetic */ TopAppBarScrollBehavior $scrollBehavior;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$SingleRowTopAppBar$colorTransitionFraction$2$1(TopAppBarScrollBehavior topAppBarScrollBehavior) {
        super(0);
        this.$scrollBehavior = topAppBarScrollBehavior;
    }

    @Override // s9.a
    public final Float invoke() {
        TopAppBarState state;
        TopAppBarScrollBehavior topAppBarScrollBehavior = this.$scrollBehavior;
        return Float.valueOf(((topAppBarScrollBehavior == null || (state = topAppBarScrollBehavior.getState()) == null) ? 0.0f : state.getOverlappedFraction()) > 0.01f ? 1.0f : 0.0f);
    }
}
