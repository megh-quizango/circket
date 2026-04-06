package androidx.compose.ui.focus;

import androidx.compose.ui.ComposeUiFlags;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.layout.PinnableContainer;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FocusRestorerNode$onEnter$1 extends t implements c {
    final /* synthetic */ FocusRestorerNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusRestorerNode$onEnter$1(FocusRestorerNode focusRestorerNode) {
        super(1);
        this.this$0 = focusRestorerNode;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((FocusEnterExitScope) obj);
        return r0.f1833a;
    }

    public final void invoke(FocusEnterExitScope focusEnterExitScope) {
        if (!ComposeUiFlags.isNoPinningInFocusRestorationEnabled) {
            PinnableContainer.PinnedHandle pinnedHandle = this.this$0.pinnedHandle;
            if (pinnedHandle != null) {
                pinnedHandle.release();
            }
            this.this$0.pinnedHandle = null;
        }
        if (FocusRequesterModifierNodeKt.restoreFocusedChild(this.this$0)) {
            return;
        }
        FocusRequester fallback = this.this$0.getFallback();
        FocusRequester.Companion companion = FocusRequester.Companion;
        if (s.b(fallback, companion.getDefault())) {
            return;
        }
        if (s.b(this.this$0.getFallback(), companion.getCancel())) {
            focusEnterExitScope.cancelFocusChange();
        } else {
            FocusRequester.m3793requestFocus3ESFkO8$default(this.this$0.getFallback(), 0, 1, null);
        }
    }
}
