package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.text.input.internal.ComposeInputMethodManager;
import androidx.compose.foundation.text.input.internal.ComposeInputMethodManager_androidKt;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class HandwritingDetectorNode$composeImm$2 extends t implements a {
    final /* synthetic */ HandwritingDetectorNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandwritingDetectorNode$composeImm$2(HandwritingDetectorNode handwritingDetectorNode) {
        super(0);
        this.this$0 = handwritingDetectorNode;
    }

    @Override // s9.a
    public final ComposeInputMethodManager invoke() {
        return ComposeInputMethodManager_androidKt.ComposeInputMethodManager(DelegatableNode_androidKt.requireView(this.this$0));
    }
}
