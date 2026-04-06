package androidx.compose.ui.focus;

import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FocusRestorerKt$saveFocusedChild$1$1 extends t implements a {
    final /* synthetic */ FocusTargetNode $this_saveFocusedChild;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusRestorerKt$saveFocusedChild$1$1(FocusTargetNode focusTargetNode) {
        super(0);
        this.$this_saveFocusedChild = focusTargetNode;
    }

    @Override // s9.a
    public final Object invoke() {
        return Integer.valueOf(this.$this_saveFocusedChild.getPreviouslyFocusedChildHash());
    }
}
