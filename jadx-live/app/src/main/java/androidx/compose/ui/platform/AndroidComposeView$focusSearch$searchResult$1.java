package androidx.compose.ui.platform;

import androidx.compose.ui.focus.FocusTargetNode;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView$focusSearch$searchResult$1 extends t implements s9.c {
    final /* synthetic */ l0 $focusTarget;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$focusSearch$searchResult$1(l0 l0Var) {
        super(1);
        this.$focusTarget = l0Var;
    }

    @Override // s9.c
    public final Boolean invoke(FocusTargetNode focusTargetNode) {
        this.$focusTarget.f2480j = focusTargetNode;
        return Boolean.TRUE;
    }
}
