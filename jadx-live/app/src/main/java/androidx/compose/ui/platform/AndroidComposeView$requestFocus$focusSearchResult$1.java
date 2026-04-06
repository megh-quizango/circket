package androidx.compose.ui.platform;

import androidx.compose.ui.focus.FocusTargetNode;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView$requestFocus$focusSearchResult$1 extends t implements s9.c {
    final /* synthetic */ int $focusDirection;
    final /* synthetic */ h0 $foundFocusable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$requestFocus$focusSearchResult$1(h0 h0Var, int i10) {
        super(1);
        this.$foundFocusable = h0Var;
        this.$focusDirection = i10;
    }

    @Override // s9.c
    public final Boolean invoke(FocusTargetNode focusTargetNode) {
        this.$foundFocusable.f2474j = true;
        return Boolean.valueOf(focusTargetNode.mo3797requestFocus3ESFkO8(this.$focusDirection));
    }
}
