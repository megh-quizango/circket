package androidx.compose.ui.focus;

import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FocusOwnerImpl$moveFocus$focusSearchSuccess$1 extends t implements c {
    final /* synthetic */ int $focusDirection;
    final /* synthetic */ l0 $requestFocusSuccess;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusOwnerImpl$moveFocus$focusSearchSuccess$1(l0 l0Var, int i10) {
        super(1);
        this.$requestFocusSuccess = l0Var;
        this.$focusDirection = i10;
    }

    @Override // s9.c
    public final Boolean invoke(FocusTargetNode focusTargetNode) {
        this.$requestFocusSuccess.f2480j = Boolean.valueOf(focusTargetNode.mo3797requestFocus3ESFkO8(this.$focusDirection));
        return (Boolean) this.$requestFocusSuccess.f2480j;
    }
}
