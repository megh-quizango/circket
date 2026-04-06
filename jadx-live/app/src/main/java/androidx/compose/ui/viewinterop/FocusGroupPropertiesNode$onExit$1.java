package androidx.compose.ui.viewinterop;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.ComposeUiFlags;
import androidx.compose.ui.focus.FocusEnterExitScope;
import androidx.compose.ui.focus.FocusInteropUtils_androidKt;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import androidx.media3.extractor.ts.TsExtractor;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class FocusGroupPropertiesNode$onExit$1 extends t implements c {
    final /* synthetic */ FocusGroupPropertiesNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusGroupPropertiesNode$onExit$1(FocusGroupPropertiesNode focusGroupPropertiesNode) {
        super(1);
        this.this$0 = focusGroupPropertiesNode;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((FocusEnterExitScope) obj);
        return r0.f1833a;
    }

    public final void invoke(FocusEnterExitScope focusEnterExitScope) {
        View viewFindNextFocusFromRect;
        View embeddedView = FocusGroupNode_androidKt.getEmbeddedView(this.this$0);
        if (ComposeUiFlags.isViewFocusFixEnabled) {
            if (embeddedView.hasFocus() || embeddedView.isFocused()) {
                embeddedView.clearFocus();
                return;
            }
            return;
        }
        if (embeddedView.hasFocus()) {
            FocusOwner focusOwner = DelegatableNodeKt.requireOwner(this.this$0).getFocusOwner();
            View viewRequireView = DelegatableNode_androidKt.requireView(this.this$0);
            if (!(embeddedView instanceof ViewGroup)) {
                if (!viewRequireView.requestFocus()) {
                    throw new IllegalStateException("host view did not take focus");
                }
                return;
            }
            Rect currentlyFocusedRect = FocusGroupNode_androidKt.getCurrentlyFocusedRect(focusOwner, viewRequireView, embeddedView);
            Integer numM3776toAndroidFocusDirection3ESFkO8 = FocusInteropUtils_androidKt.m3776toAndroidFocusDirection3ESFkO8(focusEnterExitScope.mo3760getRequestedFocusDirectiondhqQ8s());
            int iIntValue = numM3776toAndroidFocusDirection3ESFkO8 != null ? numM3776toAndroidFocusDirection3ESFkO8.intValue() : TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
            FocusFinder focusFinder = FocusFinder.getInstance();
            FocusGroupPropertiesNode focusGroupPropertiesNode = this.this$0;
            if (focusGroupPropertiesNode.getFocusedChild() != null) {
                s.e(viewRequireView, "null cannot be cast to non-null type android.view.ViewGroup");
                viewFindNextFocusFromRect = focusFinder.findNextFocus((ViewGroup) viewRequireView, focusGroupPropertiesNode.getFocusedChild(), iIntValue);
            } else {
                s.e(viewRequireView, "null cannot be cast to non-null type android.view.ViewGroup");
                viewFindNextFocusFromRect = focusFinder.findNextFocusFromRect((ViewGroup) viewRequireView, currentlyFocusedRect, iIntValue);
            }
            if (viewFindNextFocusFromRect == null || !FocusGroupNode_androidKt.containsDescendant(embeddedView, viewFindNextFocusFromRect)) {
                if (!viewRequireView.requestFocus()) {
                    throw new IllegalStateException("host view did not take focus");
                }
            } else {
                viewFindNextFocusFromRect.requestFocus(iIntValue, currentlyFocusedRect);
                focusEnterExitScope.cancelFocusChange();
            }
        }
    }
}
