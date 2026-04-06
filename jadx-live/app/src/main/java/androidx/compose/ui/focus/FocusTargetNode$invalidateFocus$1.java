package androidx.compose.ui.focus;

import d9.r0;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FocusTargetNode$invalidateFocus$1 extends t implements a {
    final /* synthetic */ l0 $focusProperties;
    final /* synthetic */ FocusTargetNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusTargetNode$invalidateFocus$1(l0 l0Var, FocusTargetNode focusTargetNode) {
        super(0);
        this.$focusProperties = l0Var;
        this.this$0 = focusTargetNode;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m3804invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m3804invoke() {
        this.$focusProperties.f2480j = this.this$0.fetchFocusProperties$ui_release();
    }
}
