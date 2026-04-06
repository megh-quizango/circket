package androidx.compose.material3;

import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AppBarKt$BottomAppBar$appBarDragModifier$1$1 extends t implements s9.c {
    final /* synthetic */ BottomAppBarScrollBehavior $scrollBehavior;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$BottomAppBar$appBarDragModifier$1$1(BottomAppBarScrollBehavior bottomAppBarScrollBehavior) {
        super(1);
        this.$scrollBehavior = bottomAppBarScrollBehavior;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return r0.f1833a;
    }

    public final void invoke(float f) {
        BottomAppBarState state = this.$scrollBehavior.getState();
        state.setHeightOffset(state.getHeightOffset() - f);
    }
}
