package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.ComposeUiFlags;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusInteropUtils_androidKt;
import androidx.compose.ui.focus.FocusOwnerImplKt;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView$keyInputModifier$1 extends t implements s9.c {
    final /* synthetic */ AndroidComposeView this$0;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidComposeView$keyInputModifier$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        final /* synthetic */ FocusDirection $focusDirection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FocusDirection focusDirection) {
            super(1);
            this.$focusDirection = focusDirection;
        }

        @Override // s9.c
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            return Boolean.valueOf(focusTargetNode.mo3797requestFocus3ESFkO8(this.$focusDirection.m3767unboximpl()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$keyInputModifier$1(AndroidComposeView androidComposeView) {
        super(1);
        this.this$0 = androidComposeView;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m5966invokeZmokQxo(((KeyEvent) obj).m5258unboximpl());
    }

    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
    public final Boolean m5966invokeZmokQxo(android.view.KeyEvent keyEvent) {
        FocusDirection focusDirectionM3777toFocusDirectionZmokQxo = FocusInteropUtils_androidKt.m3777toFocusDirectionZmokQxo(keyEvent);
        if (focusDirectionM3777toFocusDirectionZmokQxo == null || !KeyEventType.m5262equalsimpl0(KeyEvent_androidKt.m5270getTypeZmokQxo(keyEvent), KeyEventType.Companion.m5266getKeyDownCS__XNY())) {
            return Boolean.FALSE;
        }
        Integer numM3776toAndroidFocusDirection3ESFkO8 = FocusInteropUtils_androidKt.m3776toAndroidFocusDirection3ESFkO8(focusDirectionM3777toFocusDirectionZmokQxo.m3767unboximpl());
        if (ComposeUiFlags.isViewFocusFixEnabled && this.this$0.hasFocus() && numM3776toAndroidFocusDirection3ESFkO8 != null && this.this$0.mo3829moveFocusInChildren3ESFkO8(focusDirectionM3777toFocusDirectionZmokQxo.m3767unboximpl())) {
            return Boolean.TRUE;
        }
        Rect embeddedViewFocusRect = this.this$0.getEmbeddedViewFocusRect();
        Boolean boolMo3784focusSearchULY8qGw = this.this$0.getFocusOwner().mo3784focusSearchULY8qGw(focusDirectionM3777toFocusDirectionZmokQxo.m3767unboximpl(), embeddedViewFocusRect, new AndroidComposeView$keyInputModifier$1$focusWasMovedOrCancelled$1(focusDirectionM3777toFocusDirectionZmokQxo));
        if (boolMo3784focusSearchULY8qGw != null ? boolMo3784focusSearchULY8qGw.booleanValue() : true) {
            return Boolean.TRUE;
        }
        if (!FocusOwnerImplKt.m3790is1dFocusSearch3ESFkO8(focusDirectionM3777toFocusDirectionZmokQxo.m3767unboximpl())) {
            return Boolean.FALSE;
        }
        if (numM3776toAndroidFocusDirection3ESFkO8 != null) {
            View viewFindNextNonChildView = this.this$0.findNextNonChildView(numM3776toAndroidFocusDirection3ESFkO8.intValue());
            if (s.b(viewFindNextNonChildView, this.this$0)) {
                viewFindNextNonChildView = null;
            }
            if (viewFindNextNonChildView != null) {
                android.graphics.Rect androidRect = embeddedViewFocusRect != null ? RectHelper_androidKt.toAndroidRect(embeddedViewFocusRect) : null;
                if (androidRect == null) {
                    throw new IllegalStateException("Invalid rect");
                }
                View rootView = this.this$0.getRootView();
                s.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) rootView;
                viewGroup.offsetDescendantRectToMyCoords(this.this$0, androidRect);
                viewGroup.offsetRectIntoDescendantCoords(viewFindNextNonChildView, androidRect);
                if (FocusInteropUtils_androidKt.requestInteropFocus(viewFindNextNonChildView, numM3776toAndroidFocusDirection3ESFkO8, androidRect)) {
                    return Boolean.TRUE;
                }
            }
        }
        if (!this.this$0.getFocusOwner().mo3781clearFocusI7lrPNg(false, true, false, focusDirectionM3777toFocusDirectionZmokQxo.m3767unboximpl())) {
            return Boolean.TRUE;
        }
        Boolean boolMo3784focusSearchULY8qGw2 = this.this$0.getFocusOwner().mo3784focusSearchULY8qGw(focusDirectionM3777toFocusDirectionZmokQxo.m3767unboximpl(), null, new AnonymousClass1(focusDirectionM3777toFocusDirectionZmokQxo));
        return Boolean.valueOf(boolMo3784focusSearchULY8qGw2 != null ? boolMo3784focusSearchULY8qGw2.booleanValue() : true);
    }
}
