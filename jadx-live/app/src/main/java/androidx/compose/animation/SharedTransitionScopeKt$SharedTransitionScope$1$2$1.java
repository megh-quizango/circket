package androidx.compose.animation;

import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SharedTransitionScopeKt$SharedTransitionScope$1$2$1 extends t implements c {
    final /* synthetic */ SharedTransitionScopeImpl $sharedScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedTransitionScopeKt$SharedTransitionScope$1$2$1(SharedTransitionScopeImpl sharedTransitionScopeImpl) {
        super(1);
        this.$sharedScope = sharedTransitionScopeImpl;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ContentDrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(ContentDrawScope contentDrawScope) {
        contentDrawScope.drawContent();
        this.$sharedScope.drawInOverlay$animation_release(contentDrawScope);
    }
}
