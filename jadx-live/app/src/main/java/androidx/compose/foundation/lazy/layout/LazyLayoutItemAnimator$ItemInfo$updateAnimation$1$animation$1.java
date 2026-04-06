package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutItemAnimator$ItemInfo$updateAnimation$1$animation$1 extends t implements a {
    final /* synthetic */ LazyLayoutItemAnimator<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutItemAnimator$ItemInfo$updateAnimation$1$animation$1(LazyLayoutItemAnimator<T> lazyLayoutItemAnimator) {
        super(0);
        this.this$0 = lazyLayoutItemAnimator;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m862invoke() {
        DrawModifierNode drawModifierNode = ((LazyLayoutItemAnimator) this.this$0).displayingNode;
        if (drawModifierNode != null) {
            DrawModifierNodeKt.invalidateDraw(drawModifierNode);
        }
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m862invoke();
        return r0.f1833a;
    }
}
