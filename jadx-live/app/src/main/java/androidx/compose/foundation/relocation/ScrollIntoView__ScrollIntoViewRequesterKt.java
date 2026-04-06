package androidx.compose.foundation.relocation;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.unit.IntSizeKt;
import d9.r0;
import i9.e;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollIntoView__ScrollIntoViewRequesterKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.relocation.ScrollIntoView__ScrollIntoViewRequesterKt$scrollIntoView$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements a {
        final /* synthetic */ LayoutCoordinates $layoutCoordinates;
        final /* synthetic */ Rect $rect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Rect rect, LayoutCoordinates layoutCoordinates) {
            super(0);
            this.$rect = rect;
            this.$layoutCoordinates = layoutCoordinates;
        }

        @Override // s9.a
        public final Rect invoke() {
            Rect rect = this.$rect;
            if (rect != null) {
                return rect;
            }
            LayoutCoordinates layoutCoordinates = this.$layoutCoordinates;
            if (!layoutCoordinates.isAttached()) {
                layoutCoordinates = null;
            }
            if (layoutCoordinates != null) {
                return SizeKt.m3978toRectuvyYCjk(IntSizeKt.m7022toSizeozmzZPI(layoutCoordinates.mo5551getSizeYbymL2g()));
            }
            return null;
        }
    }

    public static final Object scrollIntoView(DelegatableNode delegatableNode, Rect rect, e<? super r0> eVar) {
        Object objBringChildIntoView;
        boolean zIsAttached = delegatableNode.getNode().isAttached();
        r0 r0Var = r0.f1833a;
        if (!zIsAttached) {
            return r0Var;
        }
        LayoutCoordinates layoutCoordinatesRequireLayoutCoordinates = DelegatableNodeKt.requireLayoutCoordinates(delegatableNode);
        BringIntoViewParent bringIntoViewParentFindBringIntoViewParent = BringIntoViewRequesterKt.findBringIntoViewParent(delegatableNode);
        return (bringIntoViewParentFindBringIntoViewParent != null && (objBringChildIntoView = bringIntoViewParentFindBringIntoViewParent.bringChildIntoView(layoutCoordinatesRequireLayoutCoordinates, new AnonymousClass2(rect, layoutCoordinatesRequireLayoutCoordinates), eVar)) == j9.a.f2417j) ? objBringChildIntoView : r0Var;
    }

    public static /* synthetic */ Object scrollIntoView$default(DelegatableNode delegatableNode, Rect rect, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            rect = null;
        }
        return ScrollIntoView.scrollIntoView(delegatableNode, rect, eVar);
    }
}
