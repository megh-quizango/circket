package androidx.compose.ui.layout;

import androidx.compose.ui.spatial.RelativeLayoutBounds;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class OnVisibilityChangedNode$rectChanged$1 extends t implements c {
    final /* synthetic */ OnVisibilityChangedNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnVisibilityChangedNode$rectChanged$1(OnVisibilityChangedNode onVisibilityChangedNode) {
        super(1);
        this.this$0 = onVisibilityChangedNode;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((RelativeLayoutBounds) obj);
        return r0.f1833a;
    }

    public final void invoke(RelativeLayoutBounds relativeLayoutBounds) {
        OnVisibilityChangedNode onVisibilityChangedNode = this.this$0;
        onVisibilityChangedNode.checkVisibility(onVisibilityChangedNode.getMinFractionVisible(), relativeLayoutBounds, this.this$0.getLastViewport());
    }
}
